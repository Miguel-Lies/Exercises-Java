package com.hexagonal.architecture.application.port.output;

import com.hexagonal.architecture.domain.model.User;
import com.hexagonal.architecture.domain.service.GeneratorToken;

public interface TokenGenerator {
    GeneratorToken generate(User user);
}
