package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private ArtworkRepository artworkRepository;

    @Autowired
    private NotificationService notificationService;

    public void likeArtwork(User user, Artwork artwork) {

        if (likeRepository.findByUserAndArtwork(user, artwork).isPresent()) {
            return; // already liked
        }

        Like like = new Like();
        like.setUser(user);
        like.setArtwork(artwork);

        likeRepository.save(like);

        artwork.setLikesCount(artwork.getLikesCount() + 1);
        artworkRepository.save(artwork);

        
        notificationService.sendNotification(
                artwork.getArtist(),
                user.getName() + " liked your artwork",
                "LIKE"
        );
    }
}