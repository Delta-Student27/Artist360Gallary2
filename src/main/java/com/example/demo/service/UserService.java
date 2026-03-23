package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ✅ UPDATE ARTIST PROFILE (ONLY ARTIST CAN UPDATE)
    public User updateArtistProfile(Long userId, User updatedData) {

        // 🔍 Fetch user from DB
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🚫 Restrict access to ARTIST only
        if (!"ARTIST".equalsIgnoreCase(user.getRole())) {
            throw new RuntimeException("Only artists can update profile");
        }

        // 🔥 VALIDATION (IMPORTANT)
        if (updatedData.getArtistType() == null || updatedData.getArtistType().isEmpty()) {
            throw new RuntimeException("Artist type is required");
        }

        if (updatedData.getBio() == null || updatedData.getBio().isEmpty()) {
            throw new RuntimeException("Bio is required");
        }

        if (updatedData.getExperience() == null || updatedData.getExperience().isEmpty()) {
            throw new RuntimeException("Experience is required");
        }

        // ✅ Update fields
        user.setArtistType(updatedData.getArtistType());
        user.setBio(updatedData.getBio());
        user.setExperience(updatedData.getExperience());
        user.setPortfolioLink(updatedData.getPortfolioLink());

        // 💾 Save updated user
        return userRepository.save(user);
    }

    // ✅ GET USER BY ID (OPTIONAL BUT USEFUL)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}