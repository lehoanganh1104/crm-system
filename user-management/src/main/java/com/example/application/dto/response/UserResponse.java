package com.example.application.dto.response;

import com.example.domain.valueobject.Email;
import com.example.domain.valueobject.Username;

import java.util.Set;

public record UserResponse(
        Username username,
        String fullName,
        Email email,
        String phoneNumber,
        String address,
        Set<String> roles
) {
}
