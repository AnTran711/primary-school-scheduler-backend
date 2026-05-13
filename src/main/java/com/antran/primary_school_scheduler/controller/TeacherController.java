package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.TeacherRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.TeacherResponse;
import com.antran.primary_school_scheduler.service.TeacherService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TeacherController {
    TeacherService teacherService;

    @PostMapping
    ApiResponse<TeacherResponse> createTeacher(@RequestBody @Valid TeacherRequest request) {
        return ApiResponse.<TeacherResponse>builder()
                .message("Tạo giáo viên thành công")
                .data(teacherService.createTeacher(request))
                .build();
    }

    @GetMapping("/{teacherId}")
    ApiResponse<TeacherResponse> getTeacher(@PathVariable String teacherId) {
        return ApiResponse.<TeacherResponse>builder()
                .data(teacherService.getTeacher(teacherId))
                .build();
    }

    @GetMapping
    ApiResponse<List<TeacherResponse>> getTeachers() {
        return ApiResponse.<List<TeacherResponse>>builder()
                .data(teacherService.getTeachers())
                .build();
    }

    @PutMapping("/{teacherId}")
    ApiResponse<TeacherResponse> updateTeacher(@PathVariable String teacherId, @RequestBody @Valid TeacherRequest request) {
        return ApiResponse.<TeacherResponse>builder()
                .message("Cập nhật giáo viên thành công")
                .data(teacherService.updateTeacher(teacherId, request))
                .build();

    }

    @DeleteMapping("/{teacherId}")
    ApiResponse<String> deleteTeacher(@PathVariable String teacherId) {
        teacherService.deleteTeacher(teacherId);
        return ApiResponse.<String>builder()
                .message("Xóa giáo viên thành công")
                .data("Deleted teacher with id: " + teacherId)
                .build();
    }
}
