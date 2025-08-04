package com.example.domain.listening.enums;

import lombok.Getter;

@Getter
public enum UserSortBy {
    USERNAME("username"),
    EMAIL("email"),
    CREATED_AT("createdAt");

    private final String fieldName;

    UserSortBy(String fieldName) {
        this.fieldName = fieldName;
    }
}
