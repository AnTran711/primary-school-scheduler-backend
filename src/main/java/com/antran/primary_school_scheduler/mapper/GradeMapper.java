package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.GradeRequest;
import com.antran.primary_school_scheduler.dto.response.GradeResponse;
import com.antran.primary_school_scheduler.entity.Grade;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface GradeMapper {
    @Mapping(target = "id", ignore = true)
    Grade toGrade(GradeRequest request);
    GradeResponse toGradeResponse(Grade grade);
    List<GradeResponse> toGradeResponseList(List<Grade> grades);
    void updateGrade(@MappingTarget Grade grade, GradeRequest request);
}
