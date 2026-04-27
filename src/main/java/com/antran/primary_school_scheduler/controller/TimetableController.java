package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.TimetableRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.TimetableResponse;
import com.antran.primary_school_scheduler.service.TimetableService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/timetable")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TimetableController {
    TimetableService timetableService;

    @PostMapping
    ApiResponse<TimetableResponse> solveTimetable(@RequestBody @Valid TimetableRequest request) {
        return ApiResponse.<TimetableResponse>builder()
                .data(timetableService.solveTimetable(request))
                .build();
    }
}
