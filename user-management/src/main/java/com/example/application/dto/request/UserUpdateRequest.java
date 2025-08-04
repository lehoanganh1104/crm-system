package com.example.application.dto.request;

import com.example.domain.valueobject.Email;
import com.example.domain.valueobject.Username;

public record UserUpdateRequest(
        Username username,
        String fullName,
        Email email,
        String phoneNumber,
        String address
) {
}
