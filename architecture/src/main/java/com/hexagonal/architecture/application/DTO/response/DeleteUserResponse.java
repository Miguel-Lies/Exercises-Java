package com.hexagonal.architecture.application.DTO.response;

public class DeleteUserResponse {

    private String password;

    public DeleteUserResponse(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
