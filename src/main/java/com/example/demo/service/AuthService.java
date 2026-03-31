package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${admin.secret.key}")
    private String adminSecretKey;

    // ✅ REGISTER - Regular User
    public UserDTO register(User user) {

        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Default role - ALWAYS USER (cannot set admin through regular register)
        user.setRole("USER");

        // Check if email already exists
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        User savedUser = userRepository.save(user);

        // 🔥 Return DTO (NO PASSWORD)
        return new UserDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    // ✅ REGISTER - Admin (with secret key)
    public UserDTO registerAdmin(User user, String secretKey) {

        // Validate secret key
        if (secretKey == null || !secretKey.equals(adminSecretKey)) {
            throw new RuntimeException("Invalid admin secret key");
        }

        // Check if email already exists
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Set as ADMIN
        user.setRole("ADMIN");

        User savedUser = userRepository.save(user);

        // 🔥 Return DTO (NO PASSWORD)
        return new UserDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    // ✅ LOGIN
    public UserDTO login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // 🔥 Return DTO
        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}