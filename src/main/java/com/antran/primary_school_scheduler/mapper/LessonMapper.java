package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.response.LessonOverviewResponse;
import com.antran.primary_school_scheduler.dto.response.TeacherAssigmentResponse;
import com.antran.primary_school_scheduler.entity.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface LessonMapper {
    @Mapping(source = "teacher.id", target = "teacherId")
    @Mapping(source = "teacher.name", target = "teacherName")
    @Mapping(source = "lessonCount", target = "lessonCount")
    TeacherAssigmentResponse toTeacherAssignmentResponse(Lesson lesson);

    List<TeacherAssigmentResponse> toTeacherAssignmentResponseList(List<Lesson> lessons);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "classSubject.id", target = "classSubjectId")
    @Mapping(source = "classSubject.subject.name", target = "subjectName")
    @Mapping(source = "classSubject.schoolClass.id", target = "schoolClassId")
    @Mapping(source = "classSubject.schoolClass.name", target = "className")
    @Mapping(source = "teacher.id", target = "teacherId")
    @Mapping(source = "teacher.name", target = "teacherName")
    @Mapping(source = "lessonCount", target = "lessonCount")
    LessonOverviewResponse toLessonOverviewResponse(Lesson lesson);

    List<LessonOverviewResponse> toLessonOverviewResponseList(List<Lesson> lessons);
}
