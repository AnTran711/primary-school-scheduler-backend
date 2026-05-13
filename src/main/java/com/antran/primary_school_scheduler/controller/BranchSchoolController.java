package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.BranchSchoolRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.BranchSchoolResponse;
import com.antran.primary_school_scheduler.service.BranchSchoolService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/branch-schools")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BranchSchoolController {
    BranchSchoolService branchSchoolService;

    @PostMapping
    ApiResponse<BranchSchoolResponse> createBranchSchool(@RequestBody @Valid BranchSchoolRequest request) {
        return ApiResponse.<BranchSchoolResponse>builder()
                .message("Tạo điểm trường thành công")
                .data(branchSchoolService.createBranchSchool(request))
                .build();
    }

    @GetMapping("/{branchSchoolId}")
    ApiResponse<BranchSchoolResponse> getBranchSchool(@PathVariable String branchSchoolId) {
        return ApiResponse.<BranchSchoolResponse>builder()
                .data(branchSchoolService.getBranchSchool(branchSchoolId))
                .build();
    }

    @GetMapping
    ApiResponse<List<BranchSchoolResponse>> getBranchSchools() {
        return ApiResponse.<List<BranchSchoolResponse>>builder()
                .data(branchSchoolService.getBranchSchools())
                .build();
    }

    @PutMapping("/{branchSchoolId}")
    ApiResponse<BranchSchoolResponse> updateBranchSchool(@PathVariable String branchSchoolId, @RequestBody @Valid BranchSchoolRequest request) {
        return ApiResponse.<BranchSchoolResponse>builder()
                .message("Cập nhật điểm trường thành công")
                .data(branchSchoolService.updateBranchSchool(branchSchoolId, request))
                .build();

    }

    @DeleteMapping("/{branchSchoolId}")
    ApiResponse<String> deleteBranchSchool(@PathVariable String branchSchoolId) {
        branchSchoolService.deleteBranchSchool(branchSchoolId);
        return ApiResponse.<String>builder()
                .message("Xóa điểm trường thành công")
                .data("Deleted branch school with id: " + branchSchoolId)
                .build();
    }
}
