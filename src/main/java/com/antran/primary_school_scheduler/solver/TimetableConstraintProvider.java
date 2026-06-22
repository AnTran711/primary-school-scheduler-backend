package com.antran.primary_school_scheduler.solver;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.*;
import com.antran.primary_school_scheduler.entity.LessonTimetable;
import com.antran.primary_school_scheduler.entity.Timeslot;
import com.antran.primary_school_scheduler.enums.Shift;
import org.jspecify.annotations.NonNull;

import java.time.DayOfWeek;

public class TimetableConstraintProvider implements ConstraintProvider {

    @Override
    public Constraint @NonNull [] defineConstraints(@NonNull ConstraintFactory constraintFactory) {
        return new Constraint[] {
            teacherConflict(constraintFactory),
            classConflict(constraintFactory),
            lessonMustHaveTimeslot(constraintFactory),
            teacherConsecutiveLessonsSameBranchSchool(constraintFactory),
            classSubjectNoMoreThanTwoConsecutiveLessons(constraintFactory),
            classSubjectMaxThreeLessonsPerDay(constraintFactory),
            classSubjectLessonsMustBeConsecutiveInSession(constraintFactory),
            classLessonsMustBeConsecutiveInSession(constraintFactory),
            classLessonsMustStartAtFirstPeriod(constraintFactory)
        };
    }

    // 1 giáo viên không dạy 2 lớp cùng lúc
    Constraint teacherConflict(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEachUniquePair(LessonTimetable.class,
                        Joiners.equal(LessonTimetable::getTimeslot),
                        Joiners.equal(LessonTimetable::getTeacher))
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Teacher conflict");
    }

    // 1 lớp không có 2 tiết cùng lúc
    Constraint classConflict(ConstraintFactory constraintFactory) {
        return constraintFactory.
                forEachUniquePair(LessonTimetable.class,
                        Joiners.equal(LessonTimetable::getTimeslot),
                        Joiners.equal(LessonTimetable::getSchoolClass))
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Class conflict");
    }

    // Mọi tiết phải được xếp vào 1 timeslot (không được null)
    Constraint lessonMustHaveTimeslot(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
                .filter(lesson -> lesson.getTimeslot() == null)
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Lesson must have timeslot");
    }

    // Giáo viên dạy 2 tiết liền kề phải ở cùng điểm trường
    Constraint teacherConsecutiveLessonsSameBranchSchool(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEachUniquePair(LessonTimetable.class,
                        // Cùng giáo viên
                        Joiners.equal(LessonTimetable::getTeacher),
                        // 2 tiết liền kề nhau
                        Joiners.filtering((lt1, lt2) -> isConsecutive(lt1.getTimeslot(), lt2.getTimeslot()))
                )
                // Nhưng khác điểm trường
                .filter((lt1, lt2) -> {
                    String branch1 = lt1.getClassSubject().getSchoolClass().getBranchSchool().getId();
                    String branch2 = lt2.getClassSubject().getSchoolClass().getBranchSchool().getId();
                    return !branch1.equals(branch2);
                })
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Teacher consecutive lessons must be at same branch school");
    }

    // Ràng buộc 1 lớp không học 1 môn quá 2 tiết liên tục
    Constraint classSubjectNoMoreThanTwoConsecutiveLessons(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEachUniquePair(LessonTimetable.class,
                        // Cùng ClassSubject (tức cùng lớp + cùng môn)
                        Joiners.equal(LessonTimetable::getClassSubject),
                        // 2 tiết liền kề
                        Joiners.filtering((lt1, lt2) ->
                                isConsecutive(lt1.getTimeslot(), lt2.getTimeslot()))
                )
                // Kiểm tra có tiết thứ 3 liền kề không
                .join(LessonTimetable.class,
                        // Cùng ClassSubject
                        Joiners.equal((lt1, lt2) -> lt1.getClassSubject(),
                                LessonTimetable::getClassSubject),
                        // Tiết thứ 3 liền kề với lt1 hoặc lt2
                        Joiners.filtering((lt1, lt2, lt3) ->
                                isConsecutive(lt1.getTimeslot(), lt3.getTimeslot()) ||
                                        isConsecutive(lt2.getTimeslot(), lt3.getTimeslot())
                        )
                )
                // Loại trùng: lt3 không được là lt1 hoặc lt2
                .filter((lt1, lt2, lt3) ->
                        !lt3.equals(lt1) && !lt3.equals(lt2)
                )
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Class subject no more than 2 consecutive lessons");
    }

    // Ràng buộc 1 lớp trong 1 ngày không học 1 môn quá 3 tiết
    Constraint classSubjectMaxThreeLessonsPerDay(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
                .filter(lesson -> lesson.getTimeslot() != null)
                // Group theo (ClassSubject, ngày trong tuần)
                .groupBy(
                        LessonTimetable::getClassSubject,
                        lesson -> lesson.getTimeslot().getDayOfWeek(),
                        ConstraintCollectors.count()
                )
                // Chỉ giữ những nhóm có > 3 tiết
                .filter((classSubject, dayOfWeek, count) -> count > 3)
                // Phạt số tiết vượt quá
                .penalize(HardSoftScore.ONE_HARD,
                        (classSubject, dayOfWeek, count) -> count - 3)
                .asConstraint("Class subject max 3 lessons per day");
    }

    // Record key để group theo (classSubjectId, dayOfWeek, shift)
    record SessionKey(String classSubjectId, DayOfWeek day, Shift shift) {}

    // Ràng buộc không được có khoảng trống giữa các tiết cùng môn của 1 lớp trong 1 buổi
    Constraint classSubjectLessonsMustBeConsecutiveInSession(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
                .filter(lesson -> lesson.getTimeslot() != null)
                .groupBy(
                        // Group theo (ClassSubject, ngày trong tuần, buổi)
                        lesson -> new SessionKey(
                                lesson.getClassSubject().getId(),
                                lesson.getTimeslot().getDayOfWeek(),
                                lesson.getTimeslot().getShift()
                        ),
                        // Lấy tiết nhỏ nhất
                        ConstraintCollectors.min((LessonTimetable l) -> l.getTimeslot().getPeriod().getValue()),
                        // Lấy tiết lớn nhất
                        ConstraintCollectors.max((LessonTimetable l) -> l.getTimeslot().getPeriod().getValue()),
                        // Đếm tổng số tiết
                        ConstraintCollectors.count()
                )
                // Chỉ kiểm tra khi có từ 2 tiết trở lên và có gap
                .filter((key, min, max, count) ->
                        count > 1 && (max - min + 1) > count
                )
                // Phạt
                .penalize(HardSoftScore.ONE_HARD,
                        (key, min, max, count) -> (max - min + 1) - count
                )
                .asConstraint("Class subject lessons must be consecutive in same session");
    }

    // Record key để group theo (schoolClassId, dayOfWeek, shift)
    record ClassSessionKey(String schoolClassId, DayOfWeek day, Shift shift) {}

    // Ràng buộc không được có khoảng trống giữa các tiết của 1 lớp trong 1 buổi
    Constraint classLessonsMustBeConsecutiveInSession(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
                .filter(lesson -> lesson.getTimeslot() != null)
                .groupBy(
                        // Group theo (lớp, ngày trong tuần, buổi)
                        lesson -> new ClassSessionKey(
                                lesson.getSchoolClass().getId(),
                                lesson.getTimeslot().getDayOfWeek(),
                                lesson.getTimeslot().getShift()
                        ),
                        // Lấy tiết nhỏ nhất
                        ConstraintCollectors.min((LessonTimetable l) -> l.getTimeslot().getPeriod().getValue()),
                        // Lấy tiết lớn nhất
                        ConstraintCollectors.max((LessonTimetable l) -> l.getTimeslot().getPeriod().getValue()),
                        // Đếm tổng số tiết
                        ConstraintCollectors.count()
                )
                // Lọc ra những buổi có khoảng trống (tổng số tiết trải dài lớn hơn số tiết thực học)
                .filter((key, min,  max,  count) ->
                        (max - min + 1) > count
                )
                .penalize(HardSoftScore.ONE_HARD,
                        (key, min, max, count) ->
                                (max - min + 1) - count
                )
                .asConstraint("Class lessons must be consecutive in same session without gaps");
    }

    // Ràng buộc 1 lớp trong 1 buổi thì tiết bắt đầu phải từ tiết 1
    Constraint classLessonsMustStartAtFirstPeriod(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
                .filter(lesson -> lesson.getTimeslot() != null)
                .groupBy(
                        // Group theo (lớp, ngày trong tuần, buổi)
                        lesson -> new ClassSessionKey(
                                lesson.getSchoolClass().getId(),
                                lesson.getTimeslot().getDayOfWeek(),
                                lesson.getTimeslot().getShift()
                        ),
                        // Lấy tiết nhỏ nhất
                        ConstraintCollectors.min((LessonTimetable l) -> l.getTimeslot().getPeriod().getValue())
                )
                // Lọc ra các buổi học có tiết bắt đầu lớn hơn 1 (không có tiết 1)
                .filter((key, minPeriod) ->
                        minPeriod > 1
                )
                // Phạt tương đương với số tiết bị trống ở đầu buổi
                // (Ví dụ: Bắt đầu từ tiết 3 -> minPeriod = 3 -> phạt (3 - 1) = 2 điểm HARD)
                .penalize(HardSoftScore.ONE_HARD,
                        (key, minPeriod) ->
                                minPeriod - 1
                )
                .asConstraint("Class lessons must start at period 1 in session");
    }

    // ── Helper ───────────────────────────────────────────────────────────────

    private boolean isConsecutive(Timeslot t1, Timeslot t2) {
        if (t1 == null || t2 == null) return false;

        // Phải cùng ngày và cùng buổi
        if (t1.getDayOfWeek() != t2.getDayOfWeek()) return false;
        if (t1.getShift() != t2.getShift()) return false;

        // 2 tiết liền kề = period value chênh nhau đúng 1
        return Math.abs(t1.getPeriod().getValue() - t2.getPeriod().getValue()) == 1;
    }
}
