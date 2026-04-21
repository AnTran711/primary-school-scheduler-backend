package com.antran.primary_school_scheduler.service;

import com.antran.primary_school_scheduler.dto.request.AuthRequest;
import com.antran.primary_school_scheduler.dto.request.UserUpdateRequest;
import com.antran.primary_school_scheduler.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse getMyInfo();
    List<UserResponse> getUsers();
    UserResponse updateUser(String id, UserUpdateRequest request);
    void deleteUser(String id);
    UserResponse getUser(String id);
}
