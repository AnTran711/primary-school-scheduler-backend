package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.ClassSubjectRequest;
import com.antran.primary_school_scheduler.dto.request.ClassSubjectUpdateRequest;
import com.antran.primary_school_scheduler.dto.response.ClassSubjectResponse;

import java.util.List;

public interface ClassSubjectService {
    ClassSubjectResponse createClassSubject(ClassSubjectRequest request);
    List<ClassSubjectResponse> getClassSubjectsByClassId(String schoolClassId);
    ClassSubjectResponse updateClassSubject(String id, ClassSubjectUpdateRequest request);
    void deleteClassSubject(String id);
}
