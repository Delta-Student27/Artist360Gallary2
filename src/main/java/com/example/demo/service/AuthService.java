package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 🔥 REGISTER METHOD (UPDATED)
    public User register(User user) {

        // ✅ Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // ✅ Default role if not provided
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }

        // ✅ Normalize role (avoid case issues)
        String role = user.getRole().toUpperCase();
        user.setRole(role);

        // 🔥 If ARTIST → validate profile fields
        if ("ARTIST".equals(role)) {

            if (user.getArtistType() == null || user.getArtistType().isEmpty()) {
                throw new RuntimeException("Artist type is required");
            }

            if (user.getBio() == null || user.getBio().isEmpty()) {
                throw new RuntimeException("Artist bio is required");
            }

            if (user.getExperience() == null || user.getExperience().isEmpty()) {
                throw new RuntimeException("Artist experience is required");
            }
        }

        // ✅ Save user
        return userRepository.save(user);
    }

    // 🔐 LOGIN METHOD (UNCHANGED BUT CLEAN)
    public User login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return user;
    }
}