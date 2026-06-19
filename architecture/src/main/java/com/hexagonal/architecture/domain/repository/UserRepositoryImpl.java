package com.hexagonal.architecture.domain.repository;

import com.hexagonal.architecture.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public class UserRepositoryImpl implements UserRepository {
    @Override
    public Optional<User> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.empty();
    }

    @Override
    public User delete(User user) {
        return null;
    }

    @Override
    public User save(User user) {
        return null;
    }
}
