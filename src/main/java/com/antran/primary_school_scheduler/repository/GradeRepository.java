package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradeRepository extends JpaRepository<Grade, String> {
}
