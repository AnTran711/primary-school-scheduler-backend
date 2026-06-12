package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.Teacher;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, String> {
    List<Teacher> findAllByTenantId(String tenantId, Sort sort);
}
