package com.example.domain.service.impl;

import com.example.domain.service.PasswordPolicy;
import common.exception.ErrorCode;
import common.exception.InvalidResourceException;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class PasswordPolicyImpl implements PasswordPolicy {

    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$"
    );

    @Override
    public void validate(String password) {
        if (password == null || password.isBlank()) {
            throw new InvalidResourceException(ErrorCode.INVALID_USER);
        }
        if (password.length() < 8) {
            throw new InvalidResourceException(ErrorCode.INVALID_USER);
        }
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            throw new InvalidResourceException(ErrorCode.INVALID_USER);
        }
    }
}
