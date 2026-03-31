package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ---------------------- User Retrieval ----------------------

    // Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    // Get user by email (for JWT)
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    // Get all users (for admin)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ---------------------- Artist Profile ----------------------

    public User updateArtistProfile(Long userId, User updatedData) {
        User user = getUserById(userId);

        if (!"ARTIST".equalsIgnoreCase(user.getRole())) {
            throw new RuntimeException("Only artists can update profile");
        }

        user.setArtistType(updatedData.getArtistType());
        user.setExperience(updatedData.getExperience());
        user.setBio(updatedData.getBio());
        user.setPortfolioLink(updatedData.getPortfolioLink());

        return userRepository.save(user);
    }

    // ---------------------- Followers / Following ----------------------

    public User followUser(Long userId, Long targetId) {
        if (userId.equals(targetId)) {
            throw new RuntimeException("You cannot follow yourself");
        }

        User user = getUserById(userId);
        User target = getUserById(targetId);

        if (!target.getFollowers().contains(user)) {
            target.getFollowers().add(user);
            user.getFollowing().add(target);

            userRepository.save(target);
            userRepository.save(user);
        }

        return user;
    }

    public User unfollowUser(Long userId, Long targetId) {
        if (userId.equals(targetId)) {
            throw new RuntimeException("You cannot unfollow yourself");
        }

        User user = getUserById(userId);
        User target = getUserById(targetId);

        target.getFollowers().remove(user);
        user.getFollowing().remove(target);

        userRepository.save(target);
        userRepository.save(user);

        return user;
    }

    public List<User> getFollowers(Long userId) {
        return getUserById(userId).getFollowers();
    }

    public List<User> getFollowing(Long userId) {
        return getUserById(userId).getFollowing();
    }

    // ---------------------- Admin / Delete ----------------------

    public void deleteUser(Long userId) {
        User user = getUserById(userId);
        userRepository.delete(user);
    }
}