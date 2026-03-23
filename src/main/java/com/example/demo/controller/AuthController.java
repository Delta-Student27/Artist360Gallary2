package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.config.JwtUtil;
import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;
import com.example.demo.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtUtil jwtUtil; // ✅ ADD THIS

    // ✅ REGISTER
    @PostMapping("/register")
    public UserDTO register(@RequestBody User user) {
        return authService.register(user);
    }

    // ✅ LOGIN WITH JWT
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> request) {
        try {
            String email = request.get("email").toLowerCase();
            String password = request.get("password");

            UserDTO user = authService.login(email, password);

            // 🔥 GENERATE TOKEN
            String token = jwtUtil.generateToken(user.getEmail());

            return Map.of(
                    "message", "Login successful",
                    "user", user,
                    "token", token // ✅ RETURN TOKEN
            );

        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("error", e.getMessage());
        }
    }
}