package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.LessonAssignmentRequest;
import com.antran.primary_school_scheduler.dto.response.LessonAssignmentResponse;

public interface LessonService {
    String saveLessonAssignments(LessonAssignmentRequest request);
    LessonAssignmentResponse getLessonsByClassSubject(String classSubjectId);
}
