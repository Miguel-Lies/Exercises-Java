package com.hexagonal.architecture.application.useCases.Login;

import com.hexagonal.architecture.application.DTO.request.LoginUserRequest;
import com.hexagonal.architecture.application.DTO.response.LoginUserResponse;
import com.hexagonal.architecture.application.layer.LoginUserResult;
import com.hexagonal.architecture.application.port.output.TokenGenerator;
import com.hexagonal.architecture.application.port.output.TokenValidator;
import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.repository.UserRepository;
import com.hexagonal.architecture.domain.service.GeneratorToken;
import com.hexagonal.architecture.shared.exceptions.InvalidToken;
import com.hexagonal.architecture.shared.exceptions.UserNotFound;

public class LoginUserUseCase {

    private final UserRepository repository;

    private final TokenValidator validator;

    private final TokenGenerator token;

    public LoginUserUseCase(UserRepository repository,
                            TokenValidator validator,
                            TokenGenerator token) {
        this.repository = repository;
        this.validator = validator;
        this.token = token;
    }

    public LoginUserResult execute(LoginUserRequest request) {
        User user = repository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UserNotFound("User not found"));

        boolean valid = validator.validate(request.getToken());

        if (!valid) {
            throw new InvalidToken("Invalid token");
        }
        GeneratorToken generatorToken = token.generate(user);

        return new LoginUserResult(user,generatorToken.getValue());
    }
}