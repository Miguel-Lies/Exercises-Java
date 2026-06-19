package com.hexagonal.architecture.application.useCases.CRUD;

import com.hexagonal.architecture.application.DTO.request.CreateUserRequest;
import com.hexagonal.architecture.application.layer.CreateUserResult;
import com.hexagonal.architecture.application.port.output.HashPassword;
import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.repository.UserRepository;
import com.hexagonal.architecture.domain.service.PasswordHash;

public class CreateUserUseCase {

    private final UserRepository repository;
    public HashPassword hashPassword;

    public CreateUserUseCase(UserRepository repository){
        this.repository=repository;
    }

    public User execute(CreateUserRequest request){
        PasswordHash hash=hashPassword.hash(request.getPassword());
        User user=new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(hash);

        return repository.save(user);
    }
}
