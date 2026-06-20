package com.hexagonal.architecture.application.layer;

import com.hexagonal.architecture.domain.model.User;

public class CreateUserResult {
    private final User user;
    private final String token;

    public CreateUserResult(User user, String token) {
        this.user = user;
        this.token = token;
    }

    public User getUser() {
        return user;
    }

    public String getToken() {
        return token;
    }
}
