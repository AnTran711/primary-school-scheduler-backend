package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.TeacherRequest;
import com.antran.primary_school_scheduler.dto.response.TeacherAvailabilityResponse;
import com.antran.primary_school_scheduler.dto.response.TeacherResponse;

import java.util.List;

public interface TeacherService {
    TeacherResponse createTeacher(TeacherRequest request);
    List<TeacherResponse> getTeachers();
    List<TeacherAvailabilityResponse> getTeacherWorkload();
    List<TeacherAvailabilityResponse> getTeacherAvailability(String classSubjectId);
    TeacherResponse updateTeacher(String id, TeacherRequest request);
    void deleteTeacher(String id);
}
