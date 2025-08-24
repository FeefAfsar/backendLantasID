package com.nasipadang.backend.dto;

public class LoginResponseDTO {
    private String token;
    private String name;
    private String email;

    public LoginResponseDTO(String token, String name, String email) {
        this.token = token;
        this.name = name;
        this.email = email;
    }

    public String getToken() {
        return token;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
}



