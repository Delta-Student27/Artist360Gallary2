package com.example.demo.controller;

import com.example.demo.model.Artwork;
import com.example.demo.model.User;
import com.example.demo.service.ArtworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artworks")
@CrossOrigin("*")
public class ArtworkController {

    @Autowired
    private ArtworkService artworkService;

    // ✅ Upload artwork
    @PostMapping("/upload")
    public Artwork upload(@RequestBody Artwork artwork) {
        return artworkService.uploadArtwork(artwork);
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

    // 🔥 Trending artworks
    @GetMapping("/trending")
    public List<Artwork> trending() {
        return artworkService.getTrending();
    }
}