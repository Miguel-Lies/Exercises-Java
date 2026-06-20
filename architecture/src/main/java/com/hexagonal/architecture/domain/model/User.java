package com.hexagonal.architecture.domain.model;


import com.hexagonal.architecture.domain.service.PasswordHash;

import java.util.UUID;

public class User {

    private UUID id;

    private String name;

    private String email;

    private String token;

    private PasswordHash passwordHash;

    public User(PasswordHash passwordHash){
        this.passwordHash=passwordHash;
    }



    public User() {

    }

    public User(UUID id) {
        this.id = id;
    }

    public User(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public User(UUID id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public User(String name, String email,String token) {
        this.name = name;
        this.email = email;
        this.token=token;
    }


    public User(String name, String email, PasswordHash passwordHash) {
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public PasswordHash getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(PasswordHash passwordHash) {
        this.passwordHash = passwordHash;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

}
