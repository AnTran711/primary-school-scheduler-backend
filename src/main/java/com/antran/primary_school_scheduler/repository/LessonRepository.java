package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.dto.response.TeacherAvailabilityResponse;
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
    List<Lesson> findAllByTenantId(String tenantId);
    List<Lesson> findAllByTenantIdAndClassSubject_SchoolClass_Id(String tenantId, String schoolClassId);

    @Modifying
    @Query("DELETE FROM Lesson l WHERE l.tenantId = :tenantId AND l.classSubject.id = :classSubjectId")
    void deleteAllByTenantIdAndClassSubjectId(
            @Param("tenantId") String tenantId,
            @Param("classSubjectId") String classSubjectId
    );

    @Query("""
        SELECT COALESCE(SUM(l.lessonCount), 0)
        FROM Lesson l
        WHERE l.tenantId = :tenantId
          AND l.teacher.id = :teacherId
          AND l.classSubject.id != :excludeClassSubjectId
    """)
    int sumLessonCountByTenantIdAndTeacherIdIgnorePresentClassSubject(
            @Param("tenantId") String tenantId,
            @Param("teacherId") String teacherId,
            @Param("excludeClassSubjectId") String excludeClassSubjectId
    );

    @Query("""
        SELECT COALESCE(SUM(l.lessonCount), 0)
        FROM Lesson l
        WHERE l.tenantId = :tenantId
          AND l.teacher.id = :teacherId
    """)
    int sumLessonCountByTenantIdAndTeacherId(
            @Param("tenantId") String tenantId,
            @Param("teacherId") String teacherId
    );

    @Query("""
        SELECT COALESCE(SUM(l.lessonCount), 0)
        FROM Lesson l
        WHERE l.tenantId = :tenantId
          AND l.classSubject.id = :classSubjectId
    """)
    int sumLessonCountByTenantIdAndClassSubjectId(
            @Param("tenantId") String tenantId,
            @Param("classSubjectId") String classSubjectId
    );

    @SuppressWarnings("JpaQlInspection")
    @Query("""
        SELECT new com.antran.primary_school_scheduler.dto.response.TeacherAvailabilityResponse(
            t.id, t.name, t.numberOfLessonsPerWeek, COALESCE(SUM(l.lessonCount), 0)
        )
        FROM Teacher t
        LEFT JOIN Lesson l
            ON l.teacher.id = t.id
            AND l.tenantId = :tenantId
        WHERE t.tenantId = :tenantId
        GROUP BY t.id, t.name, t.numberOfLessonsPerWeek, t.sortName
        ORDER BY t.sortName ASC, t.name ASC
    """)
    List<TeacherAvailabilityResponse> findTeacherWorkload(@Param("tenantId") String tenantId);

    @SuppressWarnings("JpaQlInspection")
    @Query("""
        SELECT new com.antran.primary_school_scheduler.dto.response.TeacherAvailabilityResponse(
            t.id, t.name, t.numberOfLessonsPerWeek, COALESCE(SUM(l.lessonCount), 0)
        )
        FROM Teacher t
        LEFT JOIN Lesson l
            ON l.teacher.id = t.id
            AND l.tenantId = :tenantId
            AND l.classSubject.id != :excludeClassSubjectId
        WHERE t.tenantId = :tenantId
        GROUP BY t.id, t.name, t.numberOfLessonsPerWeek, t.sortName
        ORDER BY t.sortName ASC, t.name ASC
    """)
    List<TeacherAvailabilityResponse> findTeacherAvailability(
            @Param("tenantId") String tenantId,
            @Param("excludeClassSubjectId") String excludeClassSubjectId
    );
}
