package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.GradeRequest;
import com.antran.primary_school_scheduler.dto.response.GradeResponse;
import com.antran.primary_school_scheduler.entity.Grade;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.GradeMapper;
import com.antran.primary_school_scheduler.repository.GradeRepository;
import com.antran.primary_school_scheduler.service.GradeService;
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
public class GradeServiceImpl implements GradeService {
    GradeRepository gradeRepository;
    GradeMapper gradeMapper;

    @Override
    @Transactional
    public GradeResponse createGrade(GradeRequest request) {
        Grade grade = gradeMapper.toGrade(request);

        return gradeMapper.toGradeResponse(gradeRepository.save(grade));
    }

    @Override
    @Transactional(readOnly = true)
    public GradeResponse getGrade(String id) {
        var grade = gradeRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Grade not found"));

        return gradeMapper.toGradeResponse(grade);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GradeResponse> getGrades() {
        String tenantId = SecurityUtils.getCurrentUserId();
        return gradeMapper.toGradeResponseList(gradeRepository.findAllByTenantId(tenantId));
    }

    @Override
    @Transactional
    public GradeResponse updateGrade(String id, GradeRequest request) {
        var grade = gradeRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Grade not found"));

        gradeMapper.updateGrade(grade, request);

        return gradeMapper.toGradeResponse(gradeRepository.save(grade));
    }

    @Override
    @Transactional
    public void deleteGrade(String id) {
        gradeRepository.deleteById(id);
    }
}
