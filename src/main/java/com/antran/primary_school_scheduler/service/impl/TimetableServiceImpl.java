package com.antran.primary_school_scheduler.service.impl;

import ai.timefold.solver.core.api.score.ScoreExplanation;
import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.solver.SolutionManager;
import ai.timefold.solver.core.api.solver.SolverManager;
import com.antran.primary_school_scheduler.dto.request.PinnedItemRequest;
import com.antran.primary_school_scheduler.dto.request.TimetableRequest;
import com.antran.primary_school_scheduler.entity.*;
import com.antran.primary_school_scheduler.enums.SolveStatus;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.TimeslotMapper;
import com.antran.primary_school_scheduler.mapper.TimetableMapper;
import com.antran.primary_school_scheduler.repository.LessonRepository;
import com.antran.primary_school_scheduler.service.TimetableService;
import com.antran.primary_school_scheduler.util.SecurityUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TimetableServiceImpl implements TimetableService {
    TimetableMapper timetableMapper;
    SolverManager<Timetable, UUID> solverManager;
    TimeslotMapper timeslotMapper;
    LessonRepository lessonRepository;

    // Lưu job trong memory (có thể dùng Redis nếu cần scale)
    Map<String, TimetableJob> jobStore = new ConcurrentHashMap<>();

    SolutionManager<Timetable, HardSoftScore> solutionManager;

    @Override
    public String startSolving(TimetableRequest request) {
        String jobId = UUID.randomUUID().toString();
        String tenantId = SecurityUtils.getCurrentUserId();

        // Tạo job với status PENDING
        jobStore.put(jobId, TimetableJob.builder()
                .jobId(jobId)
                .status(SolveStatus.PENDING)
                .build());

        // Chạy async để tránh block request
        CompletableFuture.runAsync(() -> solveAsync(jobId, tenantId, request));

        return jobId;
    }

    // Kiểm tra xem số lượng LessonTimetable của 1 lớp có lớn hơn số lượng timeslot hay không, nếu có thì trả về lỗi ngay từ đầu, không cần phải chạy solver
    private boolean checkLessonsGreaterThanTimeslots(List<LessonTimetable> lessonTimetables, List<Timeslot> timeslots) {
        Map<String, Integer> classCountMap = new HashMap<>();

        for (LessonTimetable lt : lessonTimetables) {
            String classId = lt.getSchoolClass().getId();
            classCountMap.put(classId, classCountMap.getOrDefault(classId, 0) + 1);
        }

        int timeslotCount = timeslots.size();

        for (Map.Entry<String, Integer> entry : classCountMap.entrySet()) {
            if (entry.getValue() > timeslotCount) {
                return true; // Có ít nhất 1 lớp có số lượng LessonTimetable lớn hơn số lượng timeslot
            }
        }

        return false; // Tất cả các lớp đều có số lượng LessonTimetable nhỏ hơn hoặc bằng số lượng timeslot
    }

    private void solveAsync(String jobId, String tenantId, TimetableRequest request) {
        try {
            Timetable problem = generateInitialTimetable(tenantId, request);

            if (checkLessonsGreaterThanTimeslots(problem.getLessons(), problem.getTimeslots())) {
                TimetableJob job = jobStore.get(jobId);
                job.setStatus(SolveStatus.FAILED);
                job.setErrorMessage("Số lượng tiết học của một lớp vượt quá số lượng khung giờ có sẵn. Vui lòng điều chỉnh.");
                return;
            }

            UUID problemId = UUID.fromString(jobId); // Dùng luôn jobId làm problemId cho dễ track

            jobStore.get(jobId).setStatus(SolveStatus.SOLVING);

            // Chạy solver async, với các callback để cập nhật trạng thái job
            solverManager.solveBuilder()
                    .withProblemId(problemId)
                    .withProblem(problem)
                    // Cập nhật liên tục mỗi khi tìm thấy giải pháp tốt hơn (giúp Vue frontend show kết quả real-time)
                    .withBestSolutionEventConsumer(event -> {
                        Timetable bestSolution = event.solution(); // Trích xuất giải pháp từ event

                        // --- BẮT ĐẦU DEBUG SCORE REAL-TIME ---
//                        ScoreExplanation<Timetable, HardSoftScore> explanation = solutionManager.explain(bestSolution);
//
//                        log.info("=====================================================");
//                        log.info("TÌM THẤY GIẢI PHÁP MỚI VỚI ĐIỂM: {}", explanation.getScore());
//                        log.info("Tóm tắt lỗi (Summary):\n{}", explanation.getSummary());
//
//                        explanation.getConstraintMatchTotalMap().forEach((constraintId, constraintMatchTotal) -> {
//                            int hardScore = constraintMatchTotal.getScore().hardScore();
//
//                            // Chỉ log ra các Constraint đang bị âm điểm Hard
//                            if (hardScore < 0) {
//                                log.warn("❌ Ràng buộc '{}' bị trừ {} điểm Hard. Nguyên nhân:",
//                                        constraintMatchTotal.getConstraintRef().constraintName(), hardScore);
//
//                                constraintMatchTotal.getConstraintMatchSet().forEach(match -> {
//                                    log.warn("   -> {}", match.getJustification().toString());
//                                });
//                            }
//                        });
//                        log.info("=====================================================\n");
                        // --- KẾT THÚC DEBUG SCORE ---

                        TimetableJob job = jobStore.get(jobId);
                        if (job != null) {
                            job.setResult(timetableMapper.toTimetableResponse(bestSolution));
                        }
                    })
                    // Chạy 1 lần duy nhất khi Solver kết thúc (hết thời gian config hoặc đạt điểm tuyệt đối)
                    .withFinalBestSolutionEventConsumer(event -> {
                        Timetable finalBestSolution = event.solution(); // Trích xuất giải pháp từ event

                        TimetableJob job = jobStore.get(jobId);
                        if (job != null) {
                            job.setStatus(SolveStatus.DONE);
                            job.setResult(timetableMapper.toTimetableResponse(finalBestSolution));
                            log.info("Job {} hoàn thành.", jobId);
                        }
                    })
                    // Bắt lỗi nếu có exception trong quá trình giải
                    .withExceptionHandler((problemIdParam, exception) -> {
                        TimetableJob job = jobStore.get(jobId);
                        if (job != null) {
                            job.setStatus(SolveStatus.FAILED);
                            job.setErrorMessage("Tạo thời khóa biểu thất bại: " + exception.getMessage());
                            log.error("Lỗi khi giải bài toán cho Job ID: {}", jobId, exception);
                        }
                    })
                    .run();

        } catch (Exception e) {
            TimetableJob job = jobStore.get(jobId);
            if (job != null) {
                job.setStatus(SolveStatus.FAILED);
                job.setErrorMessage("Lỗi khởi tạo bài toán.");
            }
            log.error("Lỗi init bài toán:", e);
        }
    }

    private Timetable generateInitialTimetable(String tenantId, TimetableRequest request) {
        // Get timeslots
        List<Timeslot> timeslots = timeslotMapper.toTimeslotList(request.getTimeslots());

        // Get lessons
        List<Lesson> lessons = lessonRepository.findAllByTenantId(tenantId);

        // Create lesson timetables
        List<LessonTimetable> lessonTimetables = buildLessonTimetables(lessons, request.getPinnedItems(), timeslots);

        // Shuffle để solver trông tự nhiên hơn
        Collections.shuffle(lessonTimetables);

        return Timetable.builder()
                .timeslots(timeslots)
                .lessons(lessonTimetables)
                .build();
    }

    private List<LessonTimetable> buildLessonTimetables(
            List<Lesson> lessons,
            List<PinnedItemRequest> pinnedItems,
            List<Timeslot> timeslots
    ) {
        List<LessonTimetable> result = new ArrayList<>();

        // Group pinnedItems theo classSubjectId + teacherId
        // Vì 1 cặp (classSubjectId, teacherId) có thể có nhiều tiết được ghim
        Map<String, Queue<Timeslot>> pinnedMap = new HashMap<>();

        for (PinnedItemRequest pinned: pinnedItems) {
            String key = pinned.getClassSubjectId() + "_" + pinned.getTeacherId();

            // Tìm timeslot tương ứng từ list parameter (đảm bảo timeslot này có trong list timeslots của timetable)
            Timeslot matchedTimeslot = timeslots.stream()
                            .filter(t ->
                                    t.getDayOfWeek() == pinned.getTimeslot().getDayOfWeek() &&
                                    t.getShift() == pinned.getTimeslot().getShift() &&
                                    t.getPeriod() == pinned.getTimeslot().getPeriod()
                            ).findFirst()
                            .orElseThrow(() -> new AppException(HttpStatus.BAD_REQUEST, "Timeslot được ghim không hợp lệ."));

            pinnedMap
                    .computeIfAbsent(key, k -> new LinkedList<>())
                    .add(matchedTimeslot);
        }

        for (Lesson lesson: lessons) {
            String key = lesson.getClassSubject().getId() + "_" + lesson.getTeacher().getId();
            Queue<Timeslot> pinnedTimeslots = pinnedMap.getOrDefault(key, new LinkedList<>());

            for (int i = 0; i < lesson.getLessonCount(); i++) {
                // Nếu còn timeslot được ghim → gán vào, đánh dấu isPinned = true
                // Ngược lại → để timeslot = null, isPinned = false
                boolean hasPinned = !pinnedTimeslots.isEmpty();
                Timeslot pinnedTimeslot = hasPinned ? pinnedTimeslots.poll() : null;

                result.add(LessonTimetable.builder()
                        .classSubject(lesson.getClassSubject())
                        .teacher(lesson.getTeacher())
                        .timeslot(pinnedTimeslot)
                        .pinned(hasPinned)
                        .build());
            }
        }

        return result;
    }

    @Override
    public TimetableJob getJobStatus(String jobId) {
        TimetableJob job = jobStore.get(jobId);
        if (job == null) {
            throw new AppException(HttpStatus.NOT_FOUND, "Job ID không tồn tại.");
        }

        return job;
    }
}
