package com.hexagonal.architecture.domain.repository;

import com.hexagonal.architecture.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Optional<User>findById(UUID id);
    Optional<User>findByEmail(String email);

    User delete(User user);
    User save(User user);
}
