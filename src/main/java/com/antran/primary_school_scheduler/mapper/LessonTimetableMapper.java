package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.response.LessonTimetableResponse;
import com.antran.primary_school_scheduler.entity.LessonTimetable;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface LessonTimetableMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "classSubject.id", target = "classSubjectId")
    @Mapping(source = "classSubject.subject.name", target = "subjectName")
    @Mapping(source = "classSubject.schoolClass.id", target = "schoolClassId")
    @Mapping(source = "classSubject.schoolClass.name", target = "className")
    @Mapping(source = "teacher.id", target = "teacherId")
    @Mapping(source = "teacher.name", target = "teacherName")
    @Mapping(source = "timeslot.dayOfWeek", target = "dayOfWeek")
    @Mapping(source = "timeslot.shift", target = "shift")
    @Mapping(source = "timeslot.period", target = "period")
    @Mapping(source = "pinned", target = "pinned")
    LessonTimetableResponse toLessonTimetableResponse(LessonTimetable lessonTimetable);

    List<LessonTimetableResponse> toLessonTimetableResponseList(List<LessonTimetable> lessonTimetables);
}
