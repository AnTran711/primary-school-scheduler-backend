package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.GradeRequest;
import com.antran.primary_school_scheduler.dto.response.GradeResponse;

import java.util.List;

public interface GradeService {
    GradeResponse createGrade(GradeRequest request);
    GradeResponse getGrade(String id);
    List<GradeResponse> getGrades();
    GradeResponse updateGrade(String id, GradeRequest request);
    void deleteGrade(String id);
}
