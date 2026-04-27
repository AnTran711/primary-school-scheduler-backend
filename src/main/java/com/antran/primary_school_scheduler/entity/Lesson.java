package com.antran.primary_school_scheduler.entity;

import ai.timefold.solver.core.api.domain.entity.PlanningEntity;
import ai.timefold.solver.core.api.domain.lookup.PlanningId;
import ai.timefold.solver.core.api.domain.variable.PlanningVariable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@PlanningEntity
public class Lesson {

    @PlanningId
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    ClassSubject classSubject;

    // Planning variables
    @PlanningVariable
    Timeslot timeslot;

    @PlanningVariable
    Teacher teacher;
}
