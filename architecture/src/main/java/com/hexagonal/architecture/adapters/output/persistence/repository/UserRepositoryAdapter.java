package com.hexagonal.architecture.adapters.output.persistence.repository;

import com.hexagonal.architecture.adapters.output.persistence.entity.UserEntity;
import com.hexagonal.architecture.adapters.output.persistence.mapper.UserMapper;
import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;


@Component
public class UserRepositoryAdapter implements UserRepository {

    private final JpaUserRepository jpa;
    private final UserMapper mapper;

    public UserRepositoryAdapter(JpaUserRepository jpa,UserMapper mapper){
        this.jpa=jpa;
        this.mapper=mapper;
    }

    @Override
    public Optional<User> findById(UUID id) {
        return jpa.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpa.findByEmail(email)
                .map(mapper::toDomain);
    }

    @Override
    public User delete(User user) {
        UserEntity entity=mapper.toEntity(user);
        jpa.delete(entity);
        return user;
    }

    @Override
    public User save(User user) {
        UserEntity entity=mapper.toEntity(user);
        UserEntity saved=jpa.save(entity);
        return mapper.toDomain(saved);
    }
}
