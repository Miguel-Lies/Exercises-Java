package com.hexagonal.architecture.domain.service;


public class GeneratorToken {

    private String value;

    public GeneratorToken(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
