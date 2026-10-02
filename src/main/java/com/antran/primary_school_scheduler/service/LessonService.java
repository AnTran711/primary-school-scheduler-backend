package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.LessonAssignmentRequest;
import com.antran.primary_school_scheduler.dto.response.LessonAssignmentResponse;
import com.antran.primary_school_scheduler.dto.response.LessonOverviewResponse;

import java.util.List;

public interface LessonService {
    String saveLessonAssignments(LessonAssignmentRequest request);
    LessonAssignmentResponse getLessonsAssignmentByClassSubject(String classSubjectId);
    List<LessonOverviewResponse> getLessonsOverviewByClass(String schoolClassId);
    void deleteLessonAssignmentsByClassSubject(String classSubjectId);
}
