package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.TeacherRequest;
import com.antran.primary_school_scheduler.dto.response.TeacherResponse;

import java.util.List;

public interface TeacherService {
    TeacherResponse createTeacher(TeacherRequest request);
    TeacherResponse getTeacher(String id);
    List<TeacherResponse> getTeachers();
    TeacherResponse updateTeacher(String id, TeacherRequest request);
    void deleteTeacher(String id);
}
