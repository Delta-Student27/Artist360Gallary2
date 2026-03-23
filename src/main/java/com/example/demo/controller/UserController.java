package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ Artist profile update
    @PutMapping("/artist-profile/{id}")
    public User updateArtistProfile(@PathVariable Long id,
                                    @RequestBody User user) {
        return userService.updateArtistProfile(id, user);
    }
}