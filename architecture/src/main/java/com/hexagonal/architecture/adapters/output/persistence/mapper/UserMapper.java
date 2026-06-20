package com.hexagonal.architecture.adapters.output.persistence.mapper;

import com.hexagonal.architecture.adapters.output.persistence.entity.UserEntity;
import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.service.PasswordHash;
import org.springframework.stereotype.Component;


@Component
public class UserMapper {


    public UserEntity toEntity(User user) {

        UserEntity entity = new UserEntity();

        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());
        entity.setPasswordHash(user.getPasswordHash().getValue());
        return entity;
    }

    public User toDomain(UserEntity entity) {
        User user = new User();
        user.setId(entity.getId());
        user.setName(entity.getName());
        user.setEmail(entity.getEmail());
        user.setPasswordHash(new PasswordHash(entity.getPasswordHash()));
        return user;
    }
}

