package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.response.TimetableResponse;
import com.antran.primary_school_scheduler.entity.Timetable;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", uses = { LessonTimetableMapper.class }, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TimetableMapper {
    TimetableResponse toTimetableResponse(Timetable timetable);
}
