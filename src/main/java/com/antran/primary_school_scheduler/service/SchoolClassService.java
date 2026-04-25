package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.SchoolClassRequest;
import com.antran.primary_school_scheduler.dto.response.SchoolClassResponse;

import java.util.List;

public interface SchoolClassService {
    SchoolClassResponse createSchoolClass(SchoolClassRequest request);
    SchoolClassResponse getSchoolClass(String id);
    List<SchoolClassResponse> getSchoolClasses();
    SchoolClassResponse updateSchoolClass(String id, SchoolClassRequest request);
    void deleteSchoolClass(String id);
}
