package com.example.application.mapper;

import com.example.application.dto.request.UserCreateRequest;
import com.example.application.dto.response.UserResponse;
import com.example.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreateRequest request);

    UserResponse toResponse(User user);
}
