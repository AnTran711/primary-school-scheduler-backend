package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.ClassSubject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassSubjectRepository extends JpaRepository<ClassSubject, String> {
}
