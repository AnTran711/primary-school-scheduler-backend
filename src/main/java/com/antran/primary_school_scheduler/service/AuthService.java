package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.AuthRequest;
import com.antran.primary_school_scheduler.dto.request.ChangePasswordRequest;
import com.antran.primary_school_scheduler.dto.request.IntrospectRequest;
import com.antran.primary_school_scheduler.dto.request.LogoutRequest;
import com.antran.primary_school_scheduler.dto.response.AuthResponse;
import com.antran.primary_school_scheduler.dto.response.IntrospectResponse;
import com.antran.primary_school_scheduler.dto.response.UserResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface AuthService {
    UserResponse createUser(AuthRequest request);
    AuthResponse login(AuthRequest request);
    IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException;
    void changePassword(ChangePasswordRequest request);
    void logout(LogoutRequest request) throws ParseException, JOSEException;
}
