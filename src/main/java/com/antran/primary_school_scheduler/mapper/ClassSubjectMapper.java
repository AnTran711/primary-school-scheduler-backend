package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.ClassSubjectRequest;
import com.antran.primary_school_scheduler.dto.response.ClassSubjectResponse;
import com.antran.primary_school_scheduler.entity.ClassSubject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ClassSubjectMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "schoolClass", ignore = true)
    @Mapping(target = "subject", ignore = true)
    ClassSubject toClassSubject(ClassSubjectRequest request);

    @Mapping(source = "schoolClass.id", target = "schoolClassId")
    @Mapping(source = "schoolClass.name", target = "schoolClassName")
    @Mapping(source = "subject.id", target = "subjectId")
    @Mapping(source = "subject.name", target = "subjectName")
    ClassSubjectResponse toClassSubjectResponse(ClassSubject classSubject);


    List<ClassSubjectResponse> toClassSubjectResponseList(List<ClassSubject> classSubjects);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "schoolClass", ignore = true)
    @Mapping(target = "subject", ignore = true)
    void updateClassSubject(@MappingTarget ClassSubject classSubject, ClassSubjectRequest request);
}
