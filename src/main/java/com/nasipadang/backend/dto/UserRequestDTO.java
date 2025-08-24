package com.nasipadang.backend.dto;

public class UserRequestDTO {
    private String nama;
    private String email;
    private String password;

    public String getName() {
        return nama;
    }
    public void setName(String name) {
        this.nama = name;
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
