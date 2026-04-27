package com.antran.primary_school_scheduler.entity;

import ai.timefold.solver.core.api.domain.entity.PlanningEntity;
import ai.timefold.solver.core.api.domain.lookup.PlanningId;
import ai.timefold.solver.core.api.domain.variable.PlanningVariable;
import com.antran.primary_school_scheduler.enums.Period;
import com.antran.primary_school_scheduler.enums.Shift;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.DayOfWeek;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@PlanningEntity
public class Timeslot {

    @PlanningId
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    DayOfWeek dayOfWeek;
    Shift shift;
    Period period;

    @PlanningVariable
    ClassSubject classSubject;

    @PlanningVariable
    Teacher teacher;
}
