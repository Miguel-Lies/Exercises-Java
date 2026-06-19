package com.hexagonal.architecture.domain.service;

public class PasswordHash {

    private String value;

    public PasswordHash(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
