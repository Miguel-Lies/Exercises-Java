package com.hexagonal.architecture.application.DTO.response;

public class CreateUserResponse {

    private String name;

    private String email;

    private String token;

    private String password;


    public CreateUserResponse(String name, String email,String token) {
        this.name = name;
        this.email = email;
        this.token=token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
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
}
