package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.ClassSubjectRequest;
import com.antran.primary_school_scheduler.dto.response.ClassSubjectResponse;
import com.antran.primary_school_scheduler.entity.ClassSubject;

import java.util.List;

public interface ClassSubjectService {
    ClassSubjectResponse createClassSubject(ClassSubjectRequest request);
    ClassSubjectResponse getClassSubject(String id);
    List<ClassSubjectResponse> getClassSubjects();
    ClassSubjectResponse updateClassSubject(String id, ClassSubjectRequest request);
    void deleteClassSubject(String id);
}
