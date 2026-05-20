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
            teacherConflict(constraintFactory), classConflict(constraintFactory)
        };
    }

    Constraint teacherConflict(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEachUniquePair(LessonTimetable.class,
                        Joiners.equal(LessonTimetable::getTimeslot),
                        Joiners.equal(LessonTimetable::getTeacher)) // Sử dụng helper method getTeacher()
                .filter((l1, l2) -> l1.getTeacher() != null)
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Teacher conflict");
    }

    Constraint classConflict(ConstraintFactory constraintFactory) {
        return constraintFactory.
                forEachUniquePair(LessonTimetable.class,
                        Joiners.equal(LessonTimetable::getTimeslot),
                        Joiners.equal(LessonTimetable::getSchoolClass))
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Class conflict");
    }

//    Constraint teacherEligibility(ConstraintFactory constraintFactory) {
//        return constraintFactory.forEach(ClassSubject.class)
//                .filter(cs -> cs.getTeacher() != null)
//                .filter(cs -> !cs.getTeacher().canTeach(cs.getSubject(), cs.getSchoolClass()))
//                .penalize(HardSoftScore.ONE_HARD)
//                .asConstraint("Teacher is not eligible to teach this subject in this class");
//    }

//    Constraint teacherCapacity(ConstraintFactory constraintFactory) {
//        return constraintFactory.forEach(ClassSubject.class)
//                .groupBy(ClassSubject::getTeacher, sum(ClassSubject::getLessonsPerWeek))
//                .filter((teacher, total) -> teacher != null && total != teacher.getNumberOfLessonsPerWeek())
//                .penalize(HardSoftScore.ONE_HARD)
//                .asConstraint("Teacher capacity mismatch");
//    }

//    Constraint correctTeacherType(ConstraintFactory constraintFactory) {
//        return constraintFactory.forEach(ClassSubject.class)
//                .filter(cs -> cs.getTeacher() != null)
//                .filter(cs -> {
//                    Teacher t = cs.getTeacher();
//                    // Nếu là môn bộ môn mà giáo viên không phải Specialist
//                    if (cs.getSubject().getIsSpecialistSubject() && t.getTeacherType() != TeacherType.SPECIALIST) return true;
//
//                    // Nếu là giáo viên chủ nhiệm mà đi dạy môn thường của lớp khác
//                    if (t.getTeacherType() == TeacherType.HOMEROOM && !t.getSchoolClass().equals(cs.getSchoolClass())) return true;
//
//                    return false;
//                })
//                .penalize(HardSoftScore.ONE_HARD)
//                .asConstraint("Incorrect teacher type for subject/class");
//    }


}
