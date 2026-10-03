package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.SchoolClass;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchoolClassRepository extends JpaRepository<SchoolClass, String> {
    @EntityGraph(attributePaths = {"homeroomTeacher", "branchSchool"})
    List<SchoolClass> findAllByTenantId(String tenantId, Sort sort);
    boolean existsByHomeroomTeacherId(String homeroomTeacherId);
    boolean existsByBranchSchoolId(String branchSchoolId);
}
