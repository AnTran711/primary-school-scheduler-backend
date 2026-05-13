package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.TimeslotRequest;
import com.antran.primary_school_scheduler.dto.response.TimeslotResponse;

import java.util.List;

public interface TimeslotService {
    TimeslotResponse createTimeslot(TimeslotRequest request);
    List<TimeslotResponse> getTimeslots();
    void deleteTimeslot(String id);
}
