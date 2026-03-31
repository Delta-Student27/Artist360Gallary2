package com.example.demo.service;

import com.example.demo.model.Artwork;
import com.example.demo.model.User;
import com.example.demo.repository.ArtworkRepository;
import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class ArtworkService {

    @Autowired
    private ArtworkRepository artworkRepository;

    @Autowired
    private Cloudinary cloudinary;

    // New method for multipart file upload with artist
    public Artwork uploadArtwork(MultipartFile file, String title, String description, String tags, User artist) {
        try {
            // Upload file to Cloudinary
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), Map.of("resource_type", "auto"));
            String imageUrl = (String) uploadResult.get("secure_url");

            // Create artwork object
            Artwork artwork = new Artwork();
            artwork.setTitle(title);
            artwork.setDescription(description);
            artwork.setImageUrl(imageUrl);
            artwork.setTags(tags);
            artwork.setLikesCount(0);
            artwork.setArtist(artist);  // Set the current user as artist

            // Save to database
            return artworkRepository.save(artwork);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload artwork: " + e.getMessage(), e);
        }
    }

    // Old method for backward compatibility
    public Artwork uploadArtwork(MultipartFile file, String title, String description, String tags) {
        try {
            // Upload file to Cloudinary
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), Map.of("resource_type", "auto"));
            String imageUrl = (String) uploadResult.get("secure_url");

            // Create artwork object
            Artwork artwork = new Artwork();
            artwork.setTitle(title);
            artwork.setDescription(description);
            artwork.setImageUrl(imageUrl);
            artwork.setTags(tags);
            artwork.setLikesCount(0);

            // Save to database
            return artworkRepository.save(artwork);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload artwork: " + e.getMessage(), e);
        }
    }

    // Old method kept for backward compatibility
    public Artwork uploadArtwork(Artwork artwork) {
        return artworkRepository.save(artwork);
    }

    public List<Artwork> getAllArtworks() {
        return artworkRepository.findAll();
    }

    public List<Artwork> getByArtist(User user) {
        return artworkRepository.findByArtist(user);
    }

    public List<Artwork> getArtworksByArtistId(Long artistId) {
        return artworkRepository.findByArtistId(artistId);
    }

    public List<Artwork> getTrending() {
        return artworkRepository.findTop10ByOrderByLikesCountDesc();
    }

    public void deleteArtwork(Long artworkId, User currentUser) {
        Artwork artwork = artworkRepository.findById(artworkId)
                .orElseThrow(() -> new RuntimeException("Artwork not found"));
        
        // Check if user is the artist or an admin
        if (!artwork.getArtist().getId().equals(currentUser.getId()) && 
            !"ADMIN".equalsIgnoreCase(currentUser.getRole())) {
            throw new RuntimeException("You don't have permission to delete this artwork");
        }
        
        artworkRepository.delete(artwork);
    }
}