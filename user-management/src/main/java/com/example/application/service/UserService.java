package com.example.application.service;

import com.example.application.dto.request.UserCreateRequest;
import com.example.application.dto.response.UserResponse;
import com.example.domain.listening.request.UserListingRequest;
import common.response.Pager;
import lombok.NonNull;

public interface UserService {
    UserResponse createUser(UserCreateRequest request);
    Pager<UserResponse> getAllUsers(@NonNull UserListingRequest filter);
    UserResponse getUserById(Long id);
    void deleteUserById(Long id);}