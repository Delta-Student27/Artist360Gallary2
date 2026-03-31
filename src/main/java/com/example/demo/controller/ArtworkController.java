package com.example.demo.controller;

import com.example.demo.model.Artwork;
import com.example.demo.model.User;
import com.example.demo.service.ArtworkService;
import com.example.demo.service.UserService;
import com.example.demo.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/artworks")
@CrossOrigin("*")
public class ArtworkController {

    @Autowired
    private ArtworkService artworkService;

    @Autowired
    private UserService userService;

    @Autowired
    private NotificationService notificationService;

    // ✅ Upload artwork (Fixed to accept multipart/form-data)
    @PostMapping("/upload")
    public Artwork upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("tags") String tags) {
        
        // Get current authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User currentUser = userService.getUserByEmail(email);
        
        // Upload artwork
        Artwork artwork = artworkService.uploadArtwork(file, title, description, tags, currentUser);
        
        // 🔥 Send notification to artist
        notificationService.sendNotification(
            currentUser,
            "Your artwork \"" + title + "\" has been uploaded successfully!",
            "ARTWORK_UPLOAD"
        );
        
        return artwork;
    }

    // ✅ Get all artworks
    @GetMapping
    public List<Artwork> getAll() {
        return artworkService.getAllArtworks();
    }

    // ✅ Get by artist
    @PostMapping("/artist")
    public List<Artwork> getByArtist(@RequestBody User user) {
        return artworkService.getByArtist(user);
    }

    // ✅ Get artworks by artist ID (GET endpoint)
    @GetMapping("/artist/{artistId}")
    public List<Artwork> getArtworksByArtistId(@PathVariable Long artistId) {
        return artworkService.getArtworksByArtistId(artistId);
    }

    // 🔥 Trending artworks
    @GetMapping("/trending")
    public List<Artwork> trending() {
        return artworkService.getTrending();
    }

    // ✅ Delete artwork
    @DeleteMapping("/{id}")
    public String deleteArtwork(@PathVariable Long id) {
        // Get current authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User currentUser = userService.getUserByEmail(email);
        
        artworkService.deleteArtwork(id, currentUser);
        return "Artwork deleted successfully";
    }
}