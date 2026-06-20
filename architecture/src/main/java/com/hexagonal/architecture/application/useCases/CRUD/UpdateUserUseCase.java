package com.hexagonal.architecture.application.useCases.CRUD;

import com.hexagonal.architecture.application.DTO.request.UpdateUserRequest;
import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.repository.UserRepository;
import com.hexagonal.architecture.shared.exceptions.UserNotFound;

import java.util.UUID;

public class UpdateUserUseCase {

    private final UserRepository repository;

    public UpdateUserUseCase(UserRepository repository){
        this.repository=repository;
    }

    public void execute(UUID id,UpdateUserRequest request){
        User user=repository.findById(id)
                .orElseThrow(() ->
                        new UserNotFound("User not found"));

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(request.getPassword());

        repository.save(user);
    }
}
