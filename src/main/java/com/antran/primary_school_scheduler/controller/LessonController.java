package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.LessonAssignmentRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.LessonAssignmentResponse;
import com.antran.primary_school_scheduler.dto.response.LessonOverviewResponse;
import com.antran.primary_school_scheduler.service.LessonService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/assignment")
    ApiResponse<LessonAssignmentResponse> getLessonsAssignmentByClassSubject(@RequestParam String classSubjectId) {
        return ApiResponse.<LessonAssignmentResponse>builder()
                .data(lessonService.getLessonsAssignmentByClassSubject(classSubjectId))
                .build();
    }

    @GetMapping("/overview")
    ApiResponse<List<LessonOverviewResponse>> getLessonsOverviewByClass(@RequestParam String schoolClassId) {
        return ApiResponse.<List<LessonOverviewResponse>>builder()
                .data(lessonService.getLessonsOverviewByClass(schoolClassId))
                .build();
    }

    @DeleteMapping("/assignment")
    ApiResponse<String> deleteLessonAssignmentsByClassSubject(@RequestParam String classSubjectId) {
        lessonService.deleteLessonAssignmentsByClassSubject(classSubjectId);

        return ApiResponse.<String>builder()
                .message("Xóa phân công giáo viên thành công")
                .data("Deleted lesson assignments for classSubjectId: " + classSubjectId)
                .build();
    }
}
