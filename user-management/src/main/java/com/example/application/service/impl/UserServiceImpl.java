package com.example.application.service.impl;

import com.example.application.dto.request.UserCreateRequest;

import com.example.application.dto.response.UserResponse;
import com.example.application.mapper.UserMapper;
import com.example.application.service.UserService;
import com.example.domain.event.EventPublisher;
import com.example.domain.listening.enums.SortDirection;
import com.example.domain.listening.request.UserListingRequest;
import com.example.domain.model.User;
import com.example.domain.repository.UserRepository;
import com.example.domain.service.PasswordPolicy;
import com.example.domain.service.UserDomainService;

import common.exception.DuplicateResourceException;
import common.exception.ErrorCode;
import common.exception.ResourceNotFoundException;
import common.response.Pager;
import domain.event.UserCreatedEvent;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserDomainService userDomainService;
    private final PasswordPolicy passwordPolicy;
    private final UserMapper userMapper;
    private final EventPublisher eventPublisher;

    @Override
    public UserResponse createUser(UserCreateRequest request) {
        log.info("Registering user with email: {}", request.email());

        if (userRepository.existsByUsername(request.username().getValue())) {
            throw new DuplicateResourceException(ErrorCode.USER_ALREADY_EXISTS);
        }

        if (userRepository.existsByEmail(request.email().getValue())) {
            throw new DuplicateResourceException(ErrorCode.USER_ALREADY_EXISTS);
        }

        passwordPolicy.validate(request.password());

        User user = userMapper.toUser(request);
        userDomainService.validateUser(user);

        User savedUser = userRepository.save(user);

        eventPublisher.publish(UserCreatedEvent.builder()
                .userId(savedUser.getId())
                .username(savedUser.getUsername().getValue())
                .email(savedUser.getEmail().getValue())
                .fullName(savedUser.getFullName())
                .build());

        log.info("User registered successfully with ID: {}", savedUser.getId());
        return userMapper.toResponse(savedUser);
    }

    @Override
    @Transactional
    public Pager<UserResponse> getAllUsers(@NonNull UserListingRequest filter) {
        int page = filter.page() != null ? filter.page() - 1 : 0;
        int size = filter.size() != null ? filter.size() : 10;
        Sort.Direction direction = (filter.sortDirection() == SortDirection.DESC)
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        String sortBy = filter.sortBy() != null ? filter.sortBy().name().toLowerCase() : "createdAt";

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Specification<User> spec = (root, query, cb) -> {
            if (filter.search() != null && !filter.search().isBlank()) {
                String likePattern = "%" + filter.search().toLowerCase() + "%";
                return cb.or(
                        cb.like(cb.lower(root.get("username")), likePattern),
                        cb.like(cb.lower(root.get("email")), likePattern)
                );
            }
            return cb.conjunction(); // No filter
        };

        Page<User> userPage = userRepository.findAll(spec, pageable);

        return Pager.<UserResponse>builder()
                .fromEntities(userPage.getContent(), userMapper::toResponse)
                .pageNo(userPage.getNumber() + 1)
                .size(userPage.getSize())
                .totalElements(userPage.getTotalElements())
                .build();
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.USER_NOT_FOUND));
        return userMapper.toResponse(user);
    }

    @Override
    public void deleteUserById(Long id) {
        if (userRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException(ErrorCode.USER_NOT_FOUND);
        }
        userRepository.deleteById(id);
    }
}
