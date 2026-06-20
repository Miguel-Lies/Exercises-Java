package com.hexagonal.architecture.domain.service;

import com.hexagonal.architecture.domain.model.User;

public class ValidatorToken {

    private User value;

    public ValidatorToken(User value) {
        this.value = value;
    }

    public User getValue() {
        return value;
    }

    public void setValue(User value) {
        this.value = value;
    }
}
