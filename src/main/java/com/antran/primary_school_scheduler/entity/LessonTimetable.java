package com.antran.primary_school_scheduler.entity;

import ai.timefold.solver.core.api.domain.entity.PlanningEntity;
import ai.timefold.solver.core.api.domain.lookup.PlanningId;
import ai.timefold.solver.core.api.domain.variable.PlanningVariable;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@PlanningEntity
public class LessonTimetable {
    @Builder.Default
    @PlanningId
    String id = java.util.UUID.randomUUID().toString();

    ClassSubject classSubject;
    Teacher teacher;

    @PlanningVariable(valueRangeProviderRefs = "timeslotRange")
    Timeslot timeslot;

    // Helper method để viết constraint dễ hơn
    public SchoolClass getSchoolClass() {
        return classSubject != null ? classSubject.getSchoolClass() : null;
    }
}
