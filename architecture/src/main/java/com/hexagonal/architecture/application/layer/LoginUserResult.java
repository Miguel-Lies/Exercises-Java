package com.hexagonal.architecture.application.layer;

import com.hexagonal.architecture.domain.model.User;

public class LoginUserResult {

    private User user;
    private String token;

    public LoginUserResult(User user, String token) {;
        this.user = user;
        this.token = token;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}