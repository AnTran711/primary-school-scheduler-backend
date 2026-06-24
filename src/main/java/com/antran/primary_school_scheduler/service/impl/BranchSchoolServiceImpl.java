package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.BranchSchoolRequest;
import com.antran.primary_school_scheduler.dto.response.BranchSchoolResponse;
import com.antran.primary_school_scheduler.entity.BranchSchool;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.BranchSchoolMapper;
import com.antran.primary_school_scheduler.repository.BranchSchoolRepository;
import com.antran.primary_school_scheduler.repository.SchoolClassRepository;
import com.antran.primary_school_scheduler.service.BranchSchoolService;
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
public class BranchSchoolServiceImpl implements BranchSchoolService {
    BranchSchoolRepository branchSchoolRepository;
    BranchSchoolMapper branchSchoolMapper;
    SchoolClassRepository schoolClassRepository;

    @Override
    @Transactional
    public BranchSchoolResponse createBranchSchool(BranchSchoolRequest request) {
        BranchSchool branchSchool = branchSchoolMapper.toBranchSchool(request);

        return branchSchoolMapper.toBranchSchoolResponse(branchSchoolRepository.save(branchSchool));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BranchSchoolResponse> getBranchSchools() {
        String tenantId = SecurityUtils.getCurrentUserId();

        Sort sort = Sort.by("name").ascending();
        return branchSchoolMapper.toBranchSchoolResponseList(branchSchoolRepository.findAllByTenantId(tenantId, sort));
    }

    @Override
    @Transactional
    public BranchSchoolResponse updateBranchSchool(String id, BranchSchoolRequest request) {
        var branchSchool = branchSchoolRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Branch school not found"));

        branchSchoolMapper.updateBranchSchool(branchSchool, request);

        return branchSchoolMapper.toBranchSchoolResponse(branchSchoolRepository.save(branchSchool));
    }

    @Override
    @Transactional
    public void deleteBranchSchool(String id) {
        // Kiểm tra xem có lớp học nào thuộc điểm trường này không trước khi xóa
        if (schoolClassRepository.existsByBranchSchoolId(id)) {
            throw new AppException(HttpStatus.BAD_REQUEST, "Không thể xóa điểm trường này vì vẫn còn lớp học thuộc điểm trường này.");
        }

        branchSchoolRepository.deleteById(id);
    }
}
