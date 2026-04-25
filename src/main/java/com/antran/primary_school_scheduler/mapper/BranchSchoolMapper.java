package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.BranchSchoolRequest;
import com.antran.primary_school_scheduler.dto.response.BranchSchoolResponse;
import com.antran.primary_school_scheduler.entity.BranchSchool;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface BranchSchoolMapper {
    @Mapping(target = "id", ignore = true)
    BranchSchool toBranchSchool(BranchSchoolRequest request);
    BranchSchoolResponse toBranchSchoolResponse(BranchSchool branchSchool);
    List<BranchSchoolResponse> toBranchSchoolResponseList(List<BranchSchool> branchSchools);
    void updateBranchSchool(@MappingTarget BranchSchool branchSchool, BranchSchoolRequest request);
}
