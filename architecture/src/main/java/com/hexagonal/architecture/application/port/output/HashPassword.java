package com.hexagonal.architecture.application.port.output;

import com.hexagonal.architecture.domain.service.PasswordHash;

public interface HashPassword {
    PasswordHash hash(String password);
}
