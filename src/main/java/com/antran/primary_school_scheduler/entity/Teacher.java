package com.antran.primary_school_scheduler.entity;

import com.antran.primary_school_scheduler.enums.TeacherType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "teachers")
public class Teacher extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    String id;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "lessons_per_week", nullable = false)
    int numberOfLessonsPerWeek;

    @Enumerated(EnumType.STRING)
    @Column(name = "teacher_type", nullable = false)
    TeacherType teacherType;

    // Relationships
    @OneToOne(mappedBy = "homeroomTeacher")
    @JsonIgnore
    SchoolClass schoolClass;
}
