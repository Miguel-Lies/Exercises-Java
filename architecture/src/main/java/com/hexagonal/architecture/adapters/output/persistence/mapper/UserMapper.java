package com.hexagonal.architecture.adapters.output.persistence.mapper;

import com.hexagonal.architecture.adapters.output.persistence.entity.UserEntity;
import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.service.PasswordHash;

public class UserMapper {

    public UserEntity toEntity(User user) {

        UserEntity entity = new UserEntity();

        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());
        entity.setPasswordHash(user.getPassword()
        );

        return entity;
    }

    public User toDomain(UserEntity entity) {

        return new User(
                entity.getName(),
                entity.getEmail(),
                new PasswordHash(entity.getPasswordHash())
        );
    }
}
