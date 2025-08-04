package com.example.domain.service.impl;

import com.example.domain.model.User;
import com.example.domain.service.UserDomainService;
import common.exception.ErrorCode;
import common.exception.InvalidResourceException;
import org.springframework.stereotype.Service;

@Service
public class UserDomainServiceImpl implements UserDomainService {

    @Override
    public void validateUser(User user) {
        if (user == null) {
            throw new InvalidResourceException(ErrorCode.INVALID_USER);
        }

        if (user.getUsername() == null) {
            throw new InvalidResourceException(ErrorCode.INVALID_USER);
        }

        if (user.getEmail() == null) {
            throw new InvalidResourceException(ErrorCode.INVALID_USER);
        }

        if (user.getPassword() == null || user.getPassword().length() < 8) {
            throw new InvalidResourceException(ErrorCode.INVALID_USER);
        }

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            throw new InvalidResourceException(ErrorCode.INVALID_USER);
        }
    }
}
