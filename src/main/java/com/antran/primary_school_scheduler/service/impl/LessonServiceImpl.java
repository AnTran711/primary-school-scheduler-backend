package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.LessonAssignmentRequest;
import com.antran.primary_school_scheduler.dto.request.TeacherAssignmentRequest;
import com.antran.primary_school_scheduler.dto.response.LessonAssignmentResponse;
import com.antran.primary_school_scheduler.dto.response.LessonOverviewResponse;
import com.antran.primary_school_scheduler.dto.response.TeacherAssigmentResponse;
import com.antran.primary_school_scheduler.entity.ClassSubject;
import com.antran.primary_school_scheduler.entity.Lesson;
import com.antran.primary_school_scheduler.entity.Teacher;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.LessonMapper;
import com.antran.primary_school_scheduler.repository.ClassSubjectRepository;
import com.antran.primary_school_scheduler.repository.LessonRepository;
import com.antran.primary_school_scheduler.repository.TeacherRepository;
import com.antran.primary_school_scheduler.service.LessonService;
import com.antran.primary_school_scheduler.util.SecurityUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LessonServiceImpl implements LessonService {
    ClassSubjectRepository classSubjectRepository;
    TeacherRepository teacherRepository;
    LessonRepository lessonRepository;
    LessonMapper lessonMapper;

    @Override
    @Transactional
    public String saveLessonAssignments(LessonAssignmentRequest request) {
        String tenantId = SecurityUtils.getCurrentUserId();

        ClassSubject classSubject = classSubjectRepository.findById(request.getClassSubjectId())
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Class subject not found"));

        // Validate tổng lessonCount phải nhỏ hơn hoặc bằng lessonPerWeek của classSubject
        int totalLessonCount = request.getAssignments().stream()
                .mapToInt(TeacherAssignmentRequest::getLessonCount)
                .sum();

        if (totalLessonCount > classSubject.getLessonsPerWeek()) {
            throw new AppException(HttpStatus.BAD_REQUEST, "Tổng số tiết (" + totalLessonCount + ") vượt quá số tiết của môn học ("
                    + classSubject.getLessonsPerWeek() + ")");
        }

        // Xóa tất cả phân công cũ của classSubject trước khi lưu mới
        lessonRepository.deleteAllByTenantIdAndClassSubjectId(tenantId, request.getClassSubjectId());

        // Build tất cả Lesson rồi saveAll để tối ưu performance
        List<Lesson> lessons = new ArrayList<>();

        for (var assignment : request.getAssignments()) {
            Teacher teacher = teacherRepository.findById(assignment.getTeacherId())
                    .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Teacher not found"));

            // Tổng tiết hiện tại của giáo viên (không tính ClassSubject đang xử lý)
            int currentTotal = lessonRepository.sumLessonCountByTenantIdAndTeacherIdIgnorePresentClassSubject(
                    tenantId,
                    assignment.getTeacherId(),
                    request.getClassSubjectId()
            );

            int newTotal = currentTotal + assignment.getLessonCount();

            if (newTotal > teacher.getNumberOfLessonsPerWeek()) {
                throw new AppException(
                        HttpStatus.BAD_REQUEST,
                        "Giáo viên " + teacher.getName() + " vượt quá số tiết cho phép: "
                                + newTotal + "/" + teacher.getNumberOfLessonsPerWeek() + " tiết/tuần"
                );
            }

            lessons.add(Lesson.builder()
                    .classSubject(classSubject)
                    .teacher(teacher)
                    .lessonCount(assignment.getLessonCount())
                    .build());
        }

        lessonRepository.saveAll(lessons);

        return "Lesson assignments have saved successfully";
    }

    @Override
    @Transactional(readOnly = true)
    public LessonAssignmentResponse getLessonsAssignmentByClassSubject(String classSubjectId) {
        String tenantId = SecurityUtils.getCurrentUserId();

        List<Lesson> lessons = lessonRepository.findAllByTenantIdAndClassSubjectId(tenantId, classSubjectId);

        List<TeacherAssigmentResponse> assignments = lessonMapper.toTeacherAssignmentResponseList(lessons);

        return LessonAssignmentResponse.builder()
                .classSubjectId(classSubjectId)
                .assignments(assignments)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LessonOverviewResponse> getLessonsOverviewByClass(String schoolClassId) {
        String tenantId = SecurityUtils.getCurrentUserId();

        List<Lesson> lessons = lessonRepository.findAllByTenantIdAndClassSubject_SchoolClass_Id(tenantId, schoolClassId);

        return lessonMapper.toLessonOverviewResponseList(lessons);
    }

    @Override
    @Transactional
    public void deleteLessonAssignmentsByClassSubject(String classSubjectId) {
        String tenantId = SecurityUtils.getCurrentUserId();

        ClassSubject classSubject = classSubjectRepository.findById(classSubjectId)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Class subject not found"));

        lessonRepository.deleteAllByTenantIdAndClassSubjectId(tenantId, classSubjectId);
    }
}
