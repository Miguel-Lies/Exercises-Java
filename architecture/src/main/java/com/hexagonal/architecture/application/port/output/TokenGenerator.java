package com.hexagonal.architecture.application.port.output;

import com.hexagonal.architecture.domain.model.User;

public interface TokenGenerator {
    String generate(User user);
}
