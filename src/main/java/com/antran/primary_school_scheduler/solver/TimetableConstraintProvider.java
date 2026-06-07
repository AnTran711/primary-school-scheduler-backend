package com.antran.primary_school_scheduler.solver;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.Constraint;
import ai.timefold.solver.core.api.score.stream.ConstraintFactory;
import ai.timefold.solver.core.api.score.stream.ConstraintProvider;
import ai.timefold.solver.core.api.score.stream.Joiners;
import com.antran.primary_school_scheduler.entity.LessonTimetable;
import org.jspecify.annotations.NonNull;

public class TimetableConstraintProvider implements ConstraintProvider {

    @Override
    public Constraint @NonNull [] defineConstraints(@NonNull ConstraintFactory constraintFactory) {
        return new Constraint[] {
            teacherConflict(constraintFactory), classConflict(constraintFactory), lessonMustHaveTimeslot(constraintFactory)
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
}
