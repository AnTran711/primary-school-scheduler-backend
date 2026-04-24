package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.TeacherRequest;
import com.antran.primary_school_scheduler.dto.response.TeacherResponse;
import com.antran.primary_school_scheduler.entity.Teacher;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.TeacherMapper;
import com.antran.primary_school_scheduler.repository.TeacherRepository;
import com.antran.primary_school_scheduler.service.TeacherService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TeacherServiceImpl implements TeacherService {
    TeacherRepository teacherRepository;
    TeacherMapper teacherMapper;

    @Override
    public TeacherResponse createTeacher(TeacherRequest request) {
        Teacher teacher = teacherMapper.toTeacher(request);

        Teacher savedTeacher = teacherRepository.save(teacher);

        return teacherMapper.toTeacherResponse(savedTeacher);
    }

    @Override
    public TeacherResponse getTeacher(String id) {
        var teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Teacher not found"));

        return teacherMapper.toTeacherResponse(teacher);
    }

    @Override
    public List<TeacherResponse> getTeachers() {
        return teacherMapper.toTeacherResponseList(teacherRepository.findAll());
    }

    @Override
    public TeacherResponse updateTeacher(String id, TeacherRequest request) {
        var teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Teacher not found"));

         teacherMapper.updateTeacher(teacher, request);

        return teacherMapper.toTeacherResponse(teacherRepository.save(teacher));
    }

    @Override
    public void deleteTeacher(String id) {
        teacherRepository.deleteById(id);
    }
}
