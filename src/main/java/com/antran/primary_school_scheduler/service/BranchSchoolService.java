package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.BranchSchoolRequest;
import com.antran.primary_school_scheduler.dto.request.TeacherRequest;
import com.antran.primary_school_scheduler.dto.response.BranchSchoolResponse;
import com.antran.primary_school_scheduler.dto.response.TeacherResponse;

import java.util.List;

public interface BranchSchoolService {
    BranchSchoolResponse createBranchSchool(BranchSchoolRequest request);
    BranchSchoolResponse getBranchSchool(String id);
    List<BranchSchoolResponse> getBranchSchools();
    BranchSchoolResponse updateBranchSchool(String id, BranchSchoolRequest request);
    void deleteBranchSchool(String id);
}
