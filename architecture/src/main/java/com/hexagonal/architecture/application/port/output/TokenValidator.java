package com.hexagonal.architecture.application.port.output;

public interface TokenValidator {
    boolean validate(String token);
}
