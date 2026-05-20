package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.LessonAssignmentRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.LessonAssignmentResponse;
import com.antran.primary_school_scheduler.service.LessonService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/lessons")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LessonController {
    LessonService lessonService;

    @PostMapping
    ApiResponse<String> saveLessonAssignments(@RequestBody @Valid LessonAssignmentRequest request) {
        return ApiResponse.<String>builder()
                .message("Phân công tiết học thành công")
                .data(lessonService.saveLessonAssignments(request))
                .build();
    }

    @GetMapping
    ApiResponse<LessonAssignmentResponse> getLessonsByClassSubject(@RequestParam String classSubjectId) {
        return ApiResponse.<LessonAssignmentResponse>builder()
                .data(lessonService.getLessonsByClassSubject(classSubjectId))
                .build();
    }
}
