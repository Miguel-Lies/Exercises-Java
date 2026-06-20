package com.hexagonal.architecture.application.DTO.request;

import com.hexagonal.architecture.domain.service.PasswordHash;

public class UpdateUserRequest {

    private String name;

    private String email;

    private PasswordHash password;

    public UpdateUserRequest(String name, String email, PasswordHash password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public PasswordHash getPassword() {
        return password;
    }

    public void setPassword(PasswordHash password) {
        this.password = password;
    }
}
