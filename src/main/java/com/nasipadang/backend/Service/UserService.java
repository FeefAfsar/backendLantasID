package com.nasipadang.backend.Service;

import com.nasipadang.backend.dto.LoginRequestDTO;
import com.nasipadang.backend.dto.LoginResponseDTO;
import com.nasipadang.backend.dto.UserRequestDTO;
import com.nasipadang.backend.dto.UserResponseDTO;
import com.nasipadang.backend.model.User;
import com.nasipadang.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    //login
    public LoginResponseDTO loginUser(LoginRequestDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
        .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

        if(!user.getPassword().equals(dto.getPassword())){
            throw new RuntimeException("Password salah");
        }
        String token = "dummy-token";
        return new LoginResponseDTO(token, user.getName(), user.getEmail());
    }
    // register
    public UserResponseDTO registerUser (UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        userRepository.save(user);

        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail());
    }
    // cari user berdasarkan id
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
}
