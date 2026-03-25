package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ Get user by ID (Profile view)
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // ✅ Artist profile update
    @PutMapping("/artist-profile/{id}")
    public User updateArtistProfile(@PathVariable Long id,
                                    @RequestBody User user) {
        return userService.updateArtistProfile(id, user);
    }

    // ✅ Follow user
    @PostMapping("/{id}/follow/{targetId}")
    public User followUser(@PathVariable Long id,
                           @PathVariable Long targetId) {
        return userService.followUser(id, targetId);
    }

    // ✅ Unfollow user
    @PostMapping("/{id}/unfollow/{targetId}")
    public User unfollowUser(@PathVariable Long id,
                             @PathVariable Long targetId) {
        return userService.unfollowUser(id, targetId);
    }

    // ✅ Get followers
    @GetMapping("/{id}/followers")
    public List<User> getFollowers(@PathVariable Long id) {
        return userService.getFollowers(id);
    }

    // ✅ Get following
    @GetMapping("/{id}/following")
    public List<User> getFollowing(@PathVariable Long id) {
        return userService.getFollowing(id);
    }
}