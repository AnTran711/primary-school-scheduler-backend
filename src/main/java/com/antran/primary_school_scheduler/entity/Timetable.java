package com.antran.primary_school_scheduler.entity;

import ai.timefold.solver.core.api.domain.solution.PlanningEntityCollectionProperty;
import ai.timefold.solver.core.api.domain.solution.PlanningScore;
import ai.timefold.solver.core.api.domain.solution.PlanningSolution;
import ai.timefold.solver.core.api.domain.solution.ProblemFactCollectionProperty;
import ai.timefold.solver.core.api.domain.valuerange.ValueRangeProvider;
import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@PlanningSolution
public class Timetable {

    @ValueRangeProvider(id = "timeslotRange")
    @ProblemFactCollectionProperty
    List<Timeslot> timeslots;

    @PlanningEntityCollectionProperty
    List<LessonTimetable> lessons;

    @PlanningScore
    HardSoftScore score;
}
