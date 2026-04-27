package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.SubjectRequest;
import com.antran.primary_school_scheduler.dto.response.SubjectResponse;
import com.antran.primary_school_scheduler.entity.Subject;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.SubjectMapper;
import com.antran.primary_school_scheduler.repository.SubjectRepository;
import com.antran.primary_school_scheduler.service.SubjectService;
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
public class SubjectServiceImpl implements SubjectService {
    SubjectRepository subjectRepository;
    SubjectMapper subjectMapper;

    @Override
    @Transactional
    public SubjectResponse createSubject(SubjectRequest request) {
        Subject subject = subjectMapper.toSubject(request);

        return subjectMapper.toSubjectResponse(subjectRepository.save(subject));
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectResponse getSubject(String id) {
        var subject = subjectRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Subject not found"));

        return subjectMapper.toSubjectResponse(subject);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubjectResponse> getSubjects() {
        String tenantId = SecurityUtils.getCurrentUserId();
        return subjectMapper.toSubjectResponseList(subjectRepository.findAllByTenantId(tenantId));
    }

    @Override
    @Transactional
    public SubjectResponse updateSubject(String id, SubjectRequest request) {
        var subject = subjectRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Subject not found"));

        subjectMapper.updateSubject(subject, request);

        return subjectMapper.toSubjectResponse(subjectRepository.save(subject));
    }

    @Override
    @Transactional
    public void deleteSubject(String id) {
        subjectRepository.deleteById(id);
    }
}
