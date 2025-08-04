package com.example.application.dto.request;

import com.example.domain.valueobject.Email;
import com.example.domain.valueobject.Username;

public record UserCreateRequest(
        Username username,
        String fullName,
        Email email,
        String password,
        String phoneNumber,
        String address
) {
}
