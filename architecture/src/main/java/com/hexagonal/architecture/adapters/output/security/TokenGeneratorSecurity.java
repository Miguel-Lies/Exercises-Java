package com.hexagonal.architecture.adapters.output.security;

import com.hexagonal.architecture.application.port.output.TokenGenerator;
import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.service.GeneratorToken;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TokenGeneratorSecurity implements TokenGenerator {

    private final AccessToken accessToken;

    @Override
    public GeneratorToken generate(User user) {
        String jwt = accessToken.buildToken(user.getEmail());
        return new GeneratorToken(jwt);
    }
}
