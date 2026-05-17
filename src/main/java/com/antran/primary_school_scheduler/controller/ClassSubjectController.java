package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.ClassSubjectRequest;
import com.antran.primary_school_scheduler.dto.request.ClassSubjectUpdateRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.ClassSubjectResponse;
import com.antran.primary_school_scheduler.service.ClassSubjectService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/class-subjects")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ClassSubjectController {
    ClassSubjectService classSubjectService;

    @PostMapping
    ApiResponse<ClassSubjectResponse> createClassSubject(@RequestBody @Valid ClassSubjectRequest request) {
        return ApiResponse.<ClassSubjectResponse>builder()
                .message("Tạo môn học cho lớp thành công")
                .data(classSubjectService.createClassSubject(request))
                .build();
    }

    @GetMapping
    ApiResponse<List<ClassSubjectResponse>> getClassSubjectsByClassId(@RequestParam String schoolClassId) {
        return ApiResponse.<List<ClassSubjectResponse>>builder()
                .data(classSubjectService.getClassSubjectsByClassId(schoolClassId))
                .build();
    }

    @PutMapping("/{classSubjectId}")
    ApiResponse<ClassSubjectResponse> updateClassSubject(@PathVariable String classSubjectId, @RequestBody @Valid ClassSubjectUpdateRequest request) {
        return ApiResponse.<ClassSubjectResponse>builder()
                .message("Cập nhật thông tin môn học cho lớp thành công")
                .data(classSubjectService.updateClassSubject(classSubjectId, request))
                .build();

    }

    @DeleteMapping("/{classSubjectId}")
    ApiResponse<String> deleteClassSubject(@PathVariable String classSubjectId) {
        classSubjectService.deleteClassSubject(classSubjectId);
        return ApiResponse.<String>builder()
                .message("Xóa môn học cho lớp thành công")
                .data("Deleted class subject with id: " + classSubjectId)
                .build();
    }
}
