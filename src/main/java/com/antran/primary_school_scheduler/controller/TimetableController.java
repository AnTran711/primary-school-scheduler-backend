package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.TimetableRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.TimetableResponse;
import com.antran.primary_school_scheduler.entity.TimetableJob;
import com.antran.primary_school_scheduler.service.TimetableService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/timetable")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TimetableController {
    TimetableService timetableService;

    @PostMapping("/solve")
    ApiResponse<Map<String, String>> startSolving(@RequestBody @Valid TimetableRequest request) {
        String jobId = timetableService.startSolving(request);

        return ApiResponse.<Map<String, String>>builder()
                .message("Thời khóa biểu đang được tạo. Vui lòng đợi.")
                .data(Map.of("jobId", jobId))
                .build();
    }

    @GetMapping("/status/{jobId}")
    ApiResponse<TimetableJob> getJobStatus(@PathVariable String jobId) {
        return ApiResponse.<TimetableJob>builder()
                .data(timetableService.getJobStatus(jobId))
                .build();
    }
}
