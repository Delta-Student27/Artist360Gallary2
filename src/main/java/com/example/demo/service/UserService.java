package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User updateArtistProfile(Long userId, User updatedData) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setArtistType(updatedData.getArtistType());
        user.setBio(updatedData.getBio());
        user.setExperience(updatedData.getExperience());
        user.setPortfolioLink(updatedData.getPortfolioLink());

        return userRepository.save(user);
    }
}