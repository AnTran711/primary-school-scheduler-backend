package com.antran.primary_school_scheduler.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "classes")
public class SchoolClass extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    String id;

    @Column(name = "name", nullable = false)
    String name;

    // Relationships
    @OneToOne(optional = false)
    @JoinColumn(name = "homeroom_teacher_id", unique = true)
    Teacher homeroomTeacher;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_school_id", nullable = false)
    BranchSchool branchSchool;

    @Builder.Default
    @OneToMany(mappedBy = "schoolClass", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    List<ClassSubject> classSubjects = new ArrayList<>();
}
