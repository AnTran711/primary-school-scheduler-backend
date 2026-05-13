package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.TimeslotResponse;
import com.antran.primary_school_scheduler.service.TimeslotService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/timeslots")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TimeslotController {
    TimeslotService timeslotService;

//    @PostMapping
//    ApiResponse<TimeslotResponse> createTimeslot(@RequestBody @Valid TimeslotRequest request) {
//        return ApiResponse.<TimeslotResponse>builder()
//                .data(timeslotService.createTimeslot(request))
//                .build();
//    }

    @GetMapping
    ApiResponse<List<TimeslotResponse>> getTimeslots() {
        return ApiResponse.<List<TimeslotResponse>>builder()
                .data(timeslotService.getTimeslots())
                .build();
    }

    @DeleteMapping("/{timeslotId}")
    ApiResponse<String> deleteTimeslot(@PathVariable String timeslotId) {
        timeslotService.deleteTimeslot(timeslotId);
        return ApiResponse.<String>builder()
                .data("Deleted timeslot with id: " + timeslotId)
                .build();
    }
}
