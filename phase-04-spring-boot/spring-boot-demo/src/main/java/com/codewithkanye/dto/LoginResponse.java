
package com.codewithkanye.dto;

public class LoginResponse {

    private String username;
    private String message;

    public LoginResponse() {
    }

    public LoginResponse(String username, String message) {
        this.username = username;
        this.message = message;
    }

    public String getUsername() {
        return username;
    }

    public String getMessage() {
        return message;
    }
}
