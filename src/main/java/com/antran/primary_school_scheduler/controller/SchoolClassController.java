package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.SchoolClassRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.SchoolClassResponse;
import com.antran.primary_school_scheduler.service.SchoolClassService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SchoolClassController {
    SchoolClassService schoolClassService;

    @PostMapping
    ApiResponse<SchoolClassResponse> createSchoolClass(@RequestBody @Valid SchoolClassRequest request) {
        return ApiResponse.<SchoolClassResponse>builder()
                .message("Tạo lớp học thành công")
                .data(schoolClassService.createSchoolClass(request))
                .build();
    }

    @GetMapping("/{schoolClassId}")
    ApiResponse<SchoolClassResponse> getSchoolClass(@PathVariable String schoolClassId) {
        return ApiResponse.<SchoolClassResponse>builder()
                .data(schoolClassService.getSchoolClass(schoolClassId))
                .build();
    }

    @GetMapping
    ApiResponse<List<SchoolClassResponse>> getSchoolClasses() {
        return ApiResponse.<List<SchoolClassResponse>>builder()
                .data(schoolClassService.getSchoolClasses())
                .build();
    }

    @PutMapping("/{schoolClassId}")
    ApiResponse<SchoolClassResponse> updateSchoolClass(@PathVariable String schoolClassId, @RequestBody @Valid SchoolClassRequest request) {
        return ApiResponse.<SchoolClassResponse>builder()
                .message("Cập nhật lớp học thành công")
                .data(schoolClassService.updateSchoolClass(schoolClassId, request))
                .build();

    }

    @DeleteMapping("/{schoolClassId}")
    ApiResponse<String> deleteSchoolClass(@PathVariable String schoolClassId) {
        schoolClassService.deleteSchoolClass(schoolClassId);
        return ApiResponse.<String>builder()
                .message("Xóa lớp học thành công")
                .data("Deleted school class with id: " + schoolClassId)
                .build();
    }
}
