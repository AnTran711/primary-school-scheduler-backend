package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.TimetableRequest;
import com.antran.primary_school_scheduler.dto.response.TimetableResponse;
import com.antran.primary_school_scheduler.entity.TimetableJob;

public interface TimetableService {
    String startSolving(TimetableRequest request);
    TimetableJob getJobStatus(String jobId);
}
