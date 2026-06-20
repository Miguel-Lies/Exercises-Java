package com.hexagonal.architecture.adapters.output.security;

import com.hexagonal.architecture.application.port.output.HashPassword;
import com.hexagonal.architecture.domain.service.PasswordHash;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptHashPassword implements HashPassword {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public PasswordHash hash(String rawPassword) {
        return new PasswordHash(encoder.encode(rawPassword));
    }
}
