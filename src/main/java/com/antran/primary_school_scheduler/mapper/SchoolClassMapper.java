package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.SchoolClassRequest;
import com.antran.primary_school_scheduler.dto.response.SchoolClassResponse;
import com.antran.primary_school_scheduler.entity.SchoolClass;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface SchoolClassMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "branchSchool", ignore = true)
    @Mapping(target = "homeroomTeacher", ignore = true)
    SchoolClass toSchoolClass(SchoolClassRequest request);

    @Mapping(source = "branchSchool.id", target = "branchSchoolId")
    @Mapping(source = "branchSchool.name", target = "branchSchoolName")
    @Mapping(source = "homeroomTeacher.id", target = "homeroomTeacherId")
    @Mapping(source = "homeroomTeacher.name", target = "homeroomTeacherName")
    SchoolClassResponse toSchoolClassResponse(SchoolClass schoolClass);


    List<SchoolClassResponse> toSchoolClassResponseList(List<SchoolClass> schoolClasses);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "branchSchool", ignore = true)
    @Mapping(target = "homeroomTeacher", ignore = true)
    void updateSchoolClass(@MappingTarget SchoolClass schoolClass, SchoolClassRequest request);
}
