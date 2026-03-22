package com.example.demo.controller;

import com.example.demo.model.Artwork;
import com.example.demo.model.User;
import com.example.demo.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
@CrossOrigin("*")
public class LikeController {

    @Autowired
    private LikeService likeService;

    // ✅ Like artwork
    @PostMapping
    public String like(@RequestBody LikeRequest request) {
        likeService.likeArtwork(request.getUser(), request.getArtwork());
        return "Liked successfully";
    }

    // 🔥 DTO class (important)
    static class LikeRequest {
        private User user;
        private Artwork artwork;

        public User getUser() { return user; }
        public void setUser(User user) { this.user = user; }

        public Artwork getArtwork() { return artwork; }
        public void setArtwork(Artwork artwork) { this.artwork = artwork; }
    }
}