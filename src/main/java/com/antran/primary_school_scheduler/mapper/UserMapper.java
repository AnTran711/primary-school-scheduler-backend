package com.antran.primary_school_scheduler.mapper;

import com.antran.primary_school_scheduler.dto.request.AuthRequest;
import com.antran.primary_school_scheduler.dto.request.UserUpdateRequest;
import com.antran.primary_school_scheduler.dto.response.UserResponse;
import com.antran.primary_school_scheduler.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    User toUser(AuthRequest request);
    UserResponse toUserResponse(User user);
    List<UserResponse> toUserResponseList(List<User> users);
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
