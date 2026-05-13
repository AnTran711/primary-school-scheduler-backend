package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.SubjectRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.SubjectResponse;
import com.antran.primary_school_scheduler.service.SubjectService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/subjects")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SubjectController {
    SubjectService subjectService;

    @PostMapping
    ApiResponse<SubjectResponse> createSubject(@RequestBody @Valid SubjectRequest request) {
        return ApiResponse.<SubjectResponse>builder()
                .message("Tạo môn học thành công")
                .data(subjectService.createSubject(request))
                .build();
    }

    @GetMapping("/{subjectId}")
    ApiResponse<SubjectResponse> getSubject(@PathVariable String subjectId) {
        return ApiResponse.<SubjectResponse>builder()
                .data(subjectService.getSubject(subjectId))
                .build();
    }

    @GetMapping
    ApiResponse<List<SubjectResponse>> getSubjects() {
        return ApiResponse.<List<SubjectResponse>>builder()
                .data(subjectService.getSubjects())
                .build();
    }

    @PutMapping("/{subjectId}")
    ApiResponse<SubjectResponse> updateSubject(@PathVariable String subjectId, @RequestBody @Valid SubjectRequest request) {
        return ApiResponse.<SubjectResponse>builder()
                .message("Cập nhật môn học thành công")
                .data(subjectService.updateSubject(subjectId, request))
                .build();

    }

    @DeleteMapping("/{subjectId}")
    ApiResponse<String> deleteSubject(@PathVariable String subjectId) {
        subjectService.deleteSubject(subjectId);
        return ApiResponse.<String>builder()
                .message("Xóa môn học thành công")
                .data("Deleted subject with id: " + subjectId)
                .build();
    }
}
