package com.antran.primary_school_scheduler.entity;

import ai.timefold.solver.core.api.domain.entity.PlanningEntity;
import ai.timefold.solver.core.api.domain.lookup.PlanningId;
import ai.timefold.solver.core.api.domain.variable.PlanningVariable;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@PlanningEntity
@Entity
@Table(name = "lessons")
public class Lesson extends BaseEntity {

    @Id
    @PlanningId
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    String id;

    // Relationships
    @ManyToOne
    @JoinColumn(name = "class_subject_id")
    ClassSubject classSubject;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    Teacher teacher;

    // Planning variables
    @ManyToOne
    @JoinColumn(name = "timeslot_id")
    @PlanningVariable(valueRangeProviderRefs = "timeslotRange")
    Timeslot timeslot;


    // Helper method để viết constraint dễ hơn
    public SchoolClass getSchoolClass() {
        return classSubject != null ? classSubject.getSchoolClass() : null;
    }
}
