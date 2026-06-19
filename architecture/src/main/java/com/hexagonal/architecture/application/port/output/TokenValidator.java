package com.hexagonal.architecture.application.port.output;

import com.hexagonal.architecture.domain.service.PasswordHash;

public interface TokenValidator {
    boolean validate(String token, PasswordHash hash);
}
