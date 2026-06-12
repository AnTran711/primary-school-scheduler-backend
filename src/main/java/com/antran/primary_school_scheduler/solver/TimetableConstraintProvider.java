package com.antran.primary_school_scheduler.solver;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.Constraint;
import ai.timefold.solver.core.api.score.stream.ConstraintFactory;
import ai.timefold.solver.core.api.score.stream.ConstraintProvider;
import ai.timefold.solver.core.api.score.stream.Joiners;
import com.antran.primary_school_scheduler.entity.LessonTimetable;
import com.antran.primary_school_scheduler.entity.Timeslot;
import org.jspecify.annotations.NonNull;

public class TimetableConstraintProvider implements ConstraintProvider {

    @Override
    public Constraint @NonNull [] defineConstraints(@NonNull ConstraintFactory constraintFactory) {
        return new Constraint[] {
            teacherConflict(constraintFactory),
            classConflict(constraintFactory),
            lessonMustHaveTimeslot(constraintFactory),
            teacherConsecutiveLessonsSameBranchSchool(constraintFactory)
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
