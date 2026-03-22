package com.example.demo.service;

import com.example.demo.model.Artwork;
import com.example.demo.model.User;
import com.example.demo.repository.ArtworkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtworkService {

    @Autowired
    private ArtworkRepository artworkRepository;

    public Artwork uploadArtwork(Artwork artwork) {
        return artworkRepository.save(artwork);
    }

    public List<Artwork> getAllArtworks() {
        return artworkRepository.findAll();
    }

    public List<Artwork> getByArtist(User user) {
        return artworkRepository.findByArtist(user);
    }

    public List<Artwork> getTrending() {
        return artworkRepository.findTop10ByOrderByLikesCountDesc();
    }
}