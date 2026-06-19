package com.hexagonal.architecture.application.useCases.CRUD;

import com.hexagonal.architecture.application.DTO.request.DeleteUserRequest;
import com.hexagonal.architecture.domain.repository.UserRepository;

public class DeleteUserUseCase {

    private final UserRepository repository;

    public DeleteUserUseCase(UserRepository repository){
        this.repository=repository;
    }

    public void execute(DeleteUserRequest request){

    }
}
