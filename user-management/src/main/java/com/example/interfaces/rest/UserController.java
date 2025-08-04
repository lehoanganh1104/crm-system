package com.example.interfaces.rest;

import com.example.application.dto.request.UserCreateRequest;
import com.example.application.dto.response.UserResponse;
import com.example.application.service.UserService;
import com.example.domain.listening.enums.SortDirection;
import com.example.domain.listening.enums.UserSortBy;
import com.example.domain.listening.request.UserListingRequest;
import common.response.ApiResponse;
import common.response.Pager;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    private ApiResponse<UserResponse> createUser(@RequestBody UserCreateRequest request) {
        UserResponse userResponse = userService.createUser(request);
        return ApiResponse.ok(userResponse);
    }

    @GetMapping
    public ApiResponse<Pager<UserResponse>> getAllUsers(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(defaultValue = "CREATED_AT") UserSortBy sortBy,
            @RequestParam(defaultValue = "ASC") SortDirection sortDirection
    ) {
        UserListingRequest filter = new UserListingRequest(
                search,
                page,
                size,
                sortBy,
                sortDirection
        );

        Pager<UserResponse> users = userService.getAllUsers(filter);
        return ApiResponse.ok(users);
    }
}
