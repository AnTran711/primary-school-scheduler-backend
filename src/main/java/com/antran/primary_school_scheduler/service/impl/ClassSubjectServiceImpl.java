package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.ClassSubjectRequest;
import com.antran.primary_school_scheduler.dto.response.ClassSubjectResponse;
import com.antran.primary_school_scheduler.entity.ClassSubject;
import com.antran.primary_school_scheduler.entity.SchoolClass;
import com.antran.primary_school_scheduler.entity.Subject;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.ClassSubjectMapper;
import com.antran.primary_school_scheduler.repository.ClassSubjectRepository;
import com.antran.primary_school_scheduler.repository.SchoolClassRepository;
import com.antran.primary_school_scheduler.repository.SubjectRepository;
import com.antran.primary_school_scheduler.service.ClassSubjectService;
import com.antran.primary_school_scheduler.util.SecurityUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ClassSubjectServiceImpl implements ClassSubjectService {
    ClassSubjectRepository classSubjectRepository;
    SchoolClassRepository schoolClassRepository;
    SubjectRepository subjectRepository;
    ClassSubjectMapper classSubjectMapper;

    @Override
    @Transactional
    public ClassSubjectResponse createClassSubject(ClassSubjectRequest request) {
        ClassSubject classSubject = classSubjectMapper.toClassSubject(request);

        SchoolClass schoolClass = schoolClassRepository.findById(request.getSchoolClassId())
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "School class not found"));

        classSubject.setSchoolClass(schoolClass);

        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Subject not found"));

        classSubject.setSubject(subject);

        return classSubjectMapper.toClassSubjectResponse(classSubjectRepository.save(classSubject));
    }

    @Override
    @Transactional(readOnly = true)
    public ClassSubjectResponse getClassSubject(String id) {
        var classSubject = classSubjectRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Class subject not found"));

        return classSubjectMapper.toClassSubjectResponse(classSubject);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassSubjectResponse> getClassSubjects() {
        String tenantId = SecurityUtils.getCurrentUserId();
        return classSubjectMapper.toClassSubjectResponseList(classSubjectRepository.findAllByTenantId(tenantId));
    }

    @Override
    @Transactional
    public ClassSubjectResponse updateClassSubject(String id, ClassSubjectRequest request) {
        ClassSubject classSubject = classSubjectRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Class subject not found"));

        classSubjectMapper.updateClassSubject(classSubject, request);

        if (!classSubject.getSchoolClass().getId().equals(request.getSchoolClassId())) {
            SchoolClass newSchoolClass = schoolClassRepository.findById(request.getSchoolClassId())
                    .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "School class not found"));

            classSubject.setSchoolClass(newSchoolClass);
        }

        if (!classSubject.getSubject().getId().equals(request.getSubjectId())) {
            Subject newSubject = subjectRepository.findById(request.getSubjectId())
                    .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Subject not found"));

            classSubject.setSubject(newSubject);
        }

        return classSubjectMapper.toClassSubjectResponse(classSubjectRepository.save(classSubject));
    }

    @Override
    @Transactional
    public void deleteClassSubject(String id) {
        ClassSubject classSubject = classSubjectRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Class subject not found"));

        if (classSubject.getSchoolClass() != null) {
            classSubject.getSchoolClass().getClassSubjects().remove(classSubject);
        }
        if (classSubject.getSubject() != null) {
            classSubject.getSubject().getClassSubjects().remove(classSubject);
        }

        classSubjectRepository.delete(classSubject);
    }
}
