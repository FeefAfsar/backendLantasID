package com.nasipadang.backend.controller;

import com.nasipadang.backend.Service.UserService;
import com.nasipadang.backend.dto.UserRequestDTO;
import com.nasipadang.backend.dto.UserResponseDTO;
import com.nasipadang.backend.dto.LoginRequestDTO;
import com.nasipadang.backend.dto.LoginResponseDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody UserRequestDTO request) {
        UserResponseDTO response = userService.registerUser(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request){
        LoginResponseDTO response = userService.loginUser(request);
        return ResponseEntity.ok(response);
    }
}

