package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.TeacherRequest;
import com.antran.primary_school_scheduler.dto.response.TeacherAvailabilityResponse;
import com.antran.primary_school_scheduler.dto.response.TeacherResponse;
import com.antran.primary_school_scheduler.entity.Teacher;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.TeacherMapper;
import com.antran.primary_school_scheduler.repository.LessonRepository;
import com.antran.primary_school_scheduler.repository.SubjectRepository;
import com.antran.primary_school_scheduler.repository.TeacherRepository;
import com.antran.primary_school_scheduler.service.TeacherService;
import com.antran.primary_school_scheduler.util.SecurityUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TeacherServiceImpl implements TeacherService {
    TeacherRepository teacherRepository;
    TeacherMapper teacherMapper;
    LessonRepository lessonRepository;

    @Override
    @Transactional
    public TeacherResponse createTeacher(TeacherRequest request) {
        Teacher teacher = teacherMapper.toTeacher(request);

        Teacher savedTeacher = teacherRepository.save(teacher);

        return teacherMapper.toTeacherResponse(savedTeacher);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherResponse> getTeachers() {
        String tenantId = SecurityUtils.getCurrentUserId();

        Sort sort = Sort.by("sortName").ascending().and(Sort.by("name").ascending());
        return teacherMapper.toTeacherResponseList(teacherRepository.findAllByTenantId(tenantId, sort));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherAvailabilityResponse> getTeacherWorkload() {
        String tenantId = SecurityUtils.getCurrentUserId();
        return lessonRepository.findTeacherWorkload(tenantId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherAvailabilityResponse> getTeacherAvailability(String classSubjectId) {
        String tenantId = SecurityUtils.getCurrentUserId();
        return lessonRepository.findTeacherAvailability(tenantId, classSubjectId);
    }

    @Override
    @Transactional
    public TeacherResponse updateTeacher(String id, TeacherRequest request) {
        var teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Teacher not found"));

        teacherMapper.updateTeacher(teacher, request);

        return teacherMapper.toTeacherResponse(teacherRepository.save(teacher));
    }

    @Override
    @Transactional
    public void deleteTeacher(String id) {
        teacherRepository.deleteById(id);
    }
}
