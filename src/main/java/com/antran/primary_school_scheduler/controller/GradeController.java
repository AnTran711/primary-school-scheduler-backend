package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.BranchSchoolRequest;
import com.antran.primary_school_scheduler.dto.request.GradeRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.BranchSchoolResponse;
import com.antran.primary_school_scheduler.dto.response.GradeResponse;
import com.antran.primary_school_scheduler.service.BranchSchoolService;
import com.antran.primary_school_scheduler.service.GradeService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/grades")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GradeController {
    GradeService gradeService;

    @PostMapping
    ApiResponse<GradeResponse> createGrade(@RequestBody @Valid GradeRequest request) {
        return ApiResponse.<GradeResponse>builder()
                .data(gradeService.createGrade(request))
                .build();
    }

    @GetMapping("/{gradeId}")
    ApiResponse<GradeResponse> getGrade(@PathVariable String gradeId) {
        return ApiResponse.<GradeResponse>builder()
                .data(gradeService.getGrade(gradeId))
                .build();
    }

    @GetMapping
    ApiResponse<List<GradeResponse>> getGrades() {
        return ApiResponse.<List<GradeResponse>>builder()
                .data(gradeService.getGrades())
                .build();
    }

    @PutMapping("/{gradeId}")
    ApiResponse<GradeResponse> updateGrade(@PathVariable String gradeId, @RequestBody @Valid GradeRequest request) {
        return ApiResponse.<GradeResponse>builder()
                .data(gradeService.updateGrade(gradeId, request))
                .build();

    }

    @DeleteMapping("/{gradeId}")
    ApiResponse<String> deleteGrade(@PathVariable String gradeId) {
        gradeService.deleteGrade(gradeId);
        return ApiResponse.<String>builder()
                .data("Deleted grade with id: " + gradeId)
                .build();
    }
}
