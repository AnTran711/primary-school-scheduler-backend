package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.TimetableRequest;
import com.antran.primary_school_scheduler.dto.response.TimetableResponse;

public interface TimetableService {
    TimetableResponse solveTimetable(TimetableRequest request);
}
