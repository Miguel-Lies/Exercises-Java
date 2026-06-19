package com.hexagonal.architecture.configuration.bean;

import com.hexagonal.architecture.application.useCases.CRUD.CreateUserUseCase;
import com.hexagonal.architecture.domain.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CreateUseCaseConfig {

    @Bean
    public CreateUserUseCase createUserUseCase(UserRepository repository){
        return new CreateUserUseCase(repository);
    }
}
