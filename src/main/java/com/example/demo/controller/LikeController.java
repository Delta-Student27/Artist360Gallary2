package com.example.demo.controller;

import com.example.demo.dto.LikeDTO;
import com.example.demo.model.User;
import com.example.demo.model.Artwork;
import com.example.demo.service.LikeService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/likes")
@CrossOrigin("*")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @Autowired
    private UserService userService;

    /**
     * 🔹 Toggle like/unlike an artwork
     * - Private API (JWT token required)
     * - User is determined from JWT token
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> toggleLike(@RequestBody LikeDTO likeDTO) {
        // ✅ Get email from JWT token
        String email = (String) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        // ✅ Fetch User from DB using email
        User user = userService.getUserByEmail(email);

        // ✅ Toggle like and get result
        boolean isLiked = likeService.toggleLike(user.getId(), likeDTO.getArtworkId());

        // ✅ Prepare response
        Map<String, Object> response = new HashMap<>();
        response.put("isLiked", isLiked);
        response.put("message", isLiked ? "Liked successfully" : "Unliked successfully");

        return ResponseEntity.ok(response);
    }

    /**
     * 🔹 Get all liked artworks by user
     */
    @GetMapping("/user/{userId}")
    public List<Artwork> getLikedArtworksByUser(@PathVariable Long userId) {
        return likeService.getLikedArtworksByUser(userId);
    }
}