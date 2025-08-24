package com.nasipadang.backend.dto;

public class UserResponseDTO {
    private Long id;
    private String nama;
    private String email;

    public UserResponseDTO(long id, String name, String email) {
        this.id = id;
        this.nama = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return nama;
    }
    public String getEmail() {
        return email;
    }
}
