package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, String> {
    List<Lesson> findAllByTenantIdAndClassSubjectId(String tenantId, String classSubjectId);

    @Modifying
    @Query("DELETE FROM Lesson l WHERE l.tenantId = :tenantId AND l.classSubject.id = :classSubjectId")
    void deleteAllByTenantIdAndClassSubjectId(
            @Param("tenantId") String tenantId,
            @Param("classSubjectId") String classSubjectId
    );
}
