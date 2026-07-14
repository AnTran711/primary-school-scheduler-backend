package com.antran.primary_school_scheduler.solver;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.*;
import com.antran.primary_school_scheduler.entity.LessonTimetable;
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
                .penalize(HardSoftScore.ofHard(1000))
                .asConstraint("Teacher conflict");
    }

    // 1 lớp không có 2 tiết cùng lúc
    Constraint classConflict(ConstraintFactory constraintFactory) {
        return constraintFactory.
                forEachUniquePair(LessonTimetable.class,
                        Joiners.equal(LessonTimetable::getTimeslot),
                        Joiners.equal(LessonTimetable::getSchoolClass))
                .penalize(HardSoftScore.ofHard(1000))
                .asConstraint("Class conflict");
    }

    // Mọi tiết phải được xếp vào 1 timeslot (không được null)
    Constraint lessonMustHaveTimeslot(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEachIncludingUnassigned(LessonTimetable.class)
                .filter(lesson -> lesson.getTimeslot() == null)
                .penalize(HardSoftScore.ofHard(100))
                .asConstraint("Lesson must have timeslot");
    }

    // Giáo viên dạy 2 tiết liền kề phải ở cùng điểm trường
    Constraint teacherConsecutiveLessonsSameBranchSchool(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
                .join(LessonTimetable.class,
                        Joiners.equal(LessonTimetable::getTeacher),
                        Joiners.equal(lt -> lt.getTimeslot().getDayOfWeek()),
                        Joiners.equal(lt -> lt.getTimeslot().getShift()),
                        // Ép Hash Join: Tiết của lt1 đứng ngay trước tiết của lt2
                        Joiners.equal(lt -> lt.getTimeslot().getPeriod().getValue() + 1,
                                lt -> lt.getTimeslot().getPeriod().getValue())
                )
                // Filter cuối cùng chỉ chạy trên các cặp đã thỏa mãn là liền kề -> Số lượng cực ít
                .filter((lt1, lt2) -> !lt1.getClassSubject().getSchoolClass().getBranchSchool().getId()
                        .equals(lt2.getClassSubject().getSchoolClass().getBranchSchool().getId()))
                .penalize(HardSoftScore.ofHard(100))
                .asConstraint("Teacher consecutive lessons must be at same branch school");
    }

    // Ràng buộc 1 lớp không học 1 môn quá 2 tiết liên tục
    Constraint classSubjectNoMoreThanTwoConsecutiveLessons(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
                // Tìm tiết thứ 2 nối tiếp tiết 1
                .join(LessonTimetable.class,
                        Joiners.equal(LessonTimetable::getClassSubject),
                        Joiners.equal(lt -> lt.getTimeslot().getDayOfWeek()),
                        Joiners.equal(lt -> lt.getTimeslot().getShift()),
                        Joiners.equal(lt -> lt.getTimeslot().getPeriod().getValue() + 1,
                                lt -> lt.getTimeslot().getPeriod().getValue())
                )
                // Tìm tiết thứ 3 nối tiếp tiết 2
                .join(LessonTimetable.class,
                        Joiners.equal((lt1, lt2) -> lt2.getClassSubject(), LessonTimetable::getClassSubject),
                        Joiners.equal((lt1, lt2) -> lt2.getTimeslot().getDayOfWeek(), lt -> lt.getTimeslot().getDayOfWeek()),
                        Joiners.equal((lt1, lt2) -> lt2.getTimeslot().getShift(), lt -> lt.getTimeslot().getShift()),
                        Joiners.equal((lt1, lt2) -> lt2.getTimeslot().getPeriod().getValue() + 1,
                                lt -> lt.getTimeslot().getPeriod().getValue())
                )
                .penalize(HardSoftScore.ofSoft(1))
                .asConstraint("Class subject no more than 2 consecutive lessons");
    }

    // Ràng buộc 1 lớp trong 1 ngày không học 1 môn quá 3 tiết
    Constraint classSubjectMaxThreeLessonsPerDay(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
                // Group theo (ClassSubject, ngày trong tuần)
                .groupBy(
                        LessonTimetable::getClassSubject,
                        lesson -> lesson.getTimeslot().getDayOfWeek(),
                        ConstraintCollectors.count()
                )
                // Chỉ giữ những nhóm có > 3 tiết
                .filter((classSubject, dayOfWeek, count) -> count > 3)
                // Phạt số tiết vượt quá
                .penalize(HardSoftScore.ofSoft(1),
                        (classSubject, dayOfWeek, count) -> count - 3)
                .asConstraint("Class subject max 3 lessons per day");
    }

    // Record key để group theo (classSubjectId, dayOfWeek, shift)
    record SessionKey(String classSubjectId, DayOfWeek day, Shift shift) {}

    // Ràng buộc không được có khoảng trống giữa các tiết cùng môn của 1 lớp trong 1 buổi
    Constraint classSubjectLessonsMustBeConsecutiveInSession(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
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
                .penalize(HardSoftScore.ofSoft(1),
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
                .penalize(HardSoftScore.ofSoft(1),
                        (key, min, max, count) ->
                                (max - min + 1) - count
                )
                .asConstraint("Class lessons must be consecutive in same session without gaps");
    }

    // Ràng buộc 1 lớp trong 1 buổi thì tiết bắt đầu phải từ tiết 1
    Constraint classLessonsMustStartAtFirstPeriod(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(LessonTimetable.class)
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
                .penalize(HardSoftScore.ofSoft(1),
                        (key, minPeriod) ->
                                minPeriod - 1
                )
                .asConstraint("Class lessons must start at period 1 in session");
    }
}
