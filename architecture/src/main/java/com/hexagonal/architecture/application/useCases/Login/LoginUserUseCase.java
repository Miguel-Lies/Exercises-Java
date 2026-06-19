package com.hexagonal.architecture.application.useCases.Login;

import com.hexagonal.architecture.application.DTO.request.LoginUserRequest;
import com.hexagonal.architecture.application.port.output.TokenGenerator;
import com.hexagonal.architecture.application.port.output.TokenValidator;
import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.repository.UserRepository;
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

    public String execute(LoginUserRequest request) {
        User user = repository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UserNotFound("User not found"));

        boolean valid = validator.validate(
                        request.getPassword(),
                        user.getPasswordHash()
                );

        if (!valid) {
            throw new InvalidToken("Invalid token");
        }

        return token.generate(
                user
        );
    }
}