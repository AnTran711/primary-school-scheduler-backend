package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.ClassSubject;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClassSubjectRepository extends JpaRepository<ClassSubject, String> {
    @EntityGraph(attributePaths = {"schoolClass", "subject"})
    List<ClassSubject> findAllByTenantIdAndSchoolClassId(String tenantId, String schoolClassId);
}
