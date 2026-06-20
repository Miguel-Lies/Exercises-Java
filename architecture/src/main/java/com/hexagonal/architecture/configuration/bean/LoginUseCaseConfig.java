package com.hexagonal.architecture.configuration.bean;

import com.hexagonal.architecture.application.port.output.TokenGenerator;
import com.hexagonal.architecture.application.port.output.TokenValidator;
import com.hexagonal.architecture.application.useCases.Login.LoginUserUseCase;
import com.hexagonal.architecture.domain.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoginUseCaseConfig {

    @Bean
    public LoginUserUseCase loginUserUseCase(UserRepository repository,
                                             TokenValidator tokenValidator,
                                             TokenGenerator tokenGenerator){
        return new LoginUserUseCase(repository,tokenValidator,tokenGenerator);
    }
}
