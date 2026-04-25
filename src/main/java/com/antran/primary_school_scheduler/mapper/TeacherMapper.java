package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.TeacherRequest;
import com.antran.primary_school_scheduler.dto.response.TeacherResponse;
import com.antran.primary_school_scheduler.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TeacherMapper {
    @Mapping(target = "id", ignore = true)
    Teacher toTeacher(TeacherRequest request);
    TeacherResponse toTeacherResponse(Teacher teacher);
    List<TeacherResponse> toTeacherResponseList(List<Teacher> teachers);
    void updateTeacher(@MappingTarget Teacher teacher, TeacherRequest request);
}
