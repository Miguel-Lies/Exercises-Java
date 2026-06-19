package com.hexagonal.architecture.application.useCases.CRUD;

import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.repository.UserRepository;
import com.hexagonal.architecture.shared.exceptions.UserNotFound;

import java.util.UUID;

public class SearchUserIdUseCase {

    public final UserRepository repository;

    public SearchUserIdUseCase(UserRepository repository){
        this.repository=repository;
    }

    public User execute(UUID id){
       return repository.findById(id)
                .orElseThrow(() ->
                        new UserNotFound("User not found"));
    }
}
