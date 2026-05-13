package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.SubjectRequest;
import com.antran.primary_school_scheduler.dto.request.TimeslotRequest;
import com.antran.primary_school_scheduler.dto.response.SubjectResponse;
import com.antran.primary_school_scheduler.dto.response.TimeslotResponse;
import com.antran.primary_school_scheduler.entity.Subject;
import com.antran.primary_school_scheduler.entity.Timeslot;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TimeslotMapper {
    Timeslot toTimeslot(TimeslotRequest request);
    List<Timeslot> toTimeslotList(List<TimeslotRequest> requests);
    List<TimeslotResponse> toTimeslotResponseList(List<Timeslot> timeslots);
}
