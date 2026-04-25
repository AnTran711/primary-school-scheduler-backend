package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.SubjectRequest;
import com.antran.primary_school_scheduler.dto.response.SubjectResponse;
import com.antran.primary_school_scheduler.entity.Subject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface SubjectMapper {
    @Mapping(target = "id", ignore = true)
    Subject toSubject(SubjectRequest request);
    SubjectResponse toSubjectResponse(Subject subject);
    List<SubjectResponse> toSubjectResponseList(List<Subject> subjects);
    void updateSubject(@MappingTarget Subject subject, SubjectRequest request);
}
