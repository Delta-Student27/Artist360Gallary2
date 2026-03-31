package com.example.demo.repository;

import com.example.demo.model.Artwork;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {

    List<Artwork> findByArtist(User artist);

    List<Artwork> findByArtistId(Long artistId);

    List<Artwork> findByTitleContainingIgnoreCase(String keyword);

    List<Artwork> findTop10ByOrderByLikesCountDesc(); // 🔥 Trending
}