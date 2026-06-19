package com.hexagonal.architecture.adapters.output.persistence.repository;

import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;


@Component
public class UserRepositoryAdapter implements UserRepository {

    private final JpaUserRepository jpa;

    public UserRepositoryAdapter(JpaUserRepository jpa){
        this.jpa=jpa;
    }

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
