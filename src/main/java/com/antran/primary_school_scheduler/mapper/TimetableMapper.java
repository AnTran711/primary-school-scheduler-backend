package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.TimeslotRequest;
import com.antran.primary_school_scheduler.dto.response.TimetableResponse;
import com.antran.primary_school_scheduler.entity.Timeslot;
import com.antran.primary_school_scheduler.entity.Timetable;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TimetableMapper {
    TimetableResponse toTimetableResponse(Timetable timetable);
}
