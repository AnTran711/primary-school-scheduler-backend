package com.antran.primary_school_scheduler.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "class_subjects")
public class ClassSubject extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    String id;

    @Column(name = "lessons_per_week", nullable = false)
    int lessonsPerWeek;

    // Relationships
    @ManyToOne
    @JoinColumn(name = "school_class_id", nullable = false)
    SchoolClass schoolClass;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    Subject subject;
}
