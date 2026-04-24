package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.SubjectRequest;
import com.antran.primary_school_scheduler.dto.response.SubjectResponse;

import java.util.List;

public interface SubjectService {
    SubjectResponse createSubject(SubjectRequest request);
    SubjectResponse getSubject(String id);
    List<SubjectResponse> getSubjects();
    SubjectResponse updateSubject(String id, SubjectRequest request);
    void deleteSubject(String id);
}
