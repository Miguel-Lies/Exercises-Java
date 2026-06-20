package com.hexagonal.architecture.adapters.output.security;

import com.hexagonal.architecture.application.port.output.TokenValidator;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenValidator implements TokenValidator {

    @Override
    public boolean validate(String token) {
        return false;
    }
}
