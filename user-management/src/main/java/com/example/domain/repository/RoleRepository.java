package com.example.domain.repository;

import com.example.domain.model.Role;
import com.example.domain.model.UserRole;

import java.util.Optional;

public interface RoleRepository {
    Optional<Role> findByName(UserRole name);
}
