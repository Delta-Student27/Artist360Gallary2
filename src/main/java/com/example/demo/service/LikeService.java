package com.example.demo.service;

import com.example.demo.model.Artwork;
import com.example.demo.model.Like;
import com.example.demo.model.User;
import com.example.demo.repository.ArtworkRepository;
import com.example.demo.repository.LikeRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private ArtworkRepository artworkRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationService notificationService;

    public void likeArtwork(Long userId, Long artworkId) {

        // 🔹 Fetch User & Artwork from DB
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Artwork existingArtwork = artworkRepository.findById(artworkId)
                .orElseThrow(() -> new RuntimeException("Artwork not found"));

        // 🔹 Check if already liked
        if (likeRepository.findByUserAndArtwork(existingUser, existingArtwork).isPresent()) {
            return; // already liked
        }

        // 🔹 Save like
        Like like = new Like();
        like.setUser(existingUser);
        like.setArtwork(existingArtwork);
        likeRepository.save(like);

        // 🔹 Update artwork likes count
        existingArtwork.setLikesCount(existingArtwork.getLikesCount() + 1);
        artworkRepository.save(existingArtwork);

        // 🔹 Send notification to artist
        notificationService.sendNotification(
                existingArtwork.getArtist(),
                existingUser.getName() + " liked your artwork",
                "LIKE"
        );
    }
}