package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, String> {
    List<Grade> findAllByTenantId(String tenantId);
}
