package com.antran.primary_school_scheduler.controller;

import com.antran.primary_school_scheduler.dto.request.AuthRequest;
import com.antran.primary_school_scheduler.dto.request.ChangePasswordRequest;
import com.antran.primary_school_scheduler.dto.request.IntrospectRequest;
import com.antran.primary_school_scheduler.dto.request.LogoutRequest;
import com.antran.primary_school_scheduler.dto.response.ApiResponse;
import com.antran.primary_school_scheduler.dto.response.AuthResponse;
import com.antran.primary_school_scheduler.dto.response.IntrospectResponse;
import com.antran.primary_school_scheduler.dto.response.UserResponse;
import com.antran.primary_school_scheduler.service.AuthService;
import com.nimbusds.jose.JOSEException;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthController {
    AuthService authService;

    @PostMapping("/register")
    ApiResponse<UserResponse> createUser(@RequestBody @Valid AuthRequest request) {
        return ApiResponse.<UserResponse>builder()
                .message("Tạo tài khoản thành công")
                .data(authService.createUser(request))
                .build();
    }

    @PostMapping("/login")
    ApiResponse<AuthResponse> login(@RequestBody @Valid AuthRequest request) {
        var result = authService.login(request);

        return ApiResponse.<AuthResponse>builder()
                .data(result)
                .build();
    }

    @PostMapping("/introspect")
    ApiResponse<IntrospectResponse> introspect(@RequestBody @Valid IntrospectRequest request)
            throws ParseException, JOSEException {

        var result = authService.introspect(request);

        return ApiResponse.<IntrospectResponse>builder()
                .data(result)
                .build();
    }

    @PostMapping("/change-password")
    ApiResponse<Void> changePassword(@RequestBody @Valid ChangePasswordRequest request) {
        authService.changePassword(request);
        return ApiResponse.<Void>builder()
                .build();
    }

    @PostMapping("/logout")
    ApiResponse<Void> logout(@RequestBody @Valid LogoutRequest request)
            throws ParseException, JOSEException {

        authService.logout(request);

        return ApiResponse.<Void>builder()
                .build();
    }
}
