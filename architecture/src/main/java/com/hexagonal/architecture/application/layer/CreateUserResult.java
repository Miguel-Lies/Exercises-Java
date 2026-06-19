package com.hexagonal.architecture.application.layer;

import com.hexagonal.architecture.domain.service.PasswordHash;

public class CreateUserResult {
    private String name;
    private String email;
    private String password;
    private PasswordHash hash;

    public CreateUserResult(String name, String email, PasswordHash hash) {
        this.name = name;
        this.email = email;
        this.hash=hash;
    }
    public CreateUserResult(String email, PasswordHash hash) {
        this.email = email;
        this.hash=hash;
    }

    public CreateUserResult() {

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public PasswordHash getHash() {
        return hash;
    }

    public void setHash(PasswordHash hash) {
        this.hash = hash;
    }
}
