package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.BranchSchool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchSchoolRepository extends JpaRepository<BranchSchool, String> {
}
