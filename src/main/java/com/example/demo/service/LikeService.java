package com.example.demo.service;

import com.example.demo.model.Artwork;
import com.example.demo.model.Notification;
import com.example.demo.model.User;
import com.example.demo.model.Like;
import com.example.demo.repository.ArtworkRepository;
import com.example.demo.repository.LikeRepository;
import com.example.demo.repository.NotificationRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private ArtworkRepository artworkRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationService notificationService;


    public void likeArtwork(Long userId, Long artworkId) {

        // ✅ Fetch user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Fetch artwork
        Artwork artwork = artworkRepository.findById(artworkId)
                .orElseThrow(() -> new RuntimeException("Artwork not found"));

        // ✅ Save like (your existing logic)
        Like like = new Like();
        like.setUser(user);
        like.setArtwork(artwork);

        likeRepository.save(like);

        // 🔥 CREATE NOTIFICATION
        Notification notification = new Notification();
        notification.setUser(artwork.getArtist()); // 👈 artist gets notification
        notification.setMessage(user.getName() + " liked your artwork");
        notification.setType("LIKE");

        notificationRepository.save(notification);
    }

}