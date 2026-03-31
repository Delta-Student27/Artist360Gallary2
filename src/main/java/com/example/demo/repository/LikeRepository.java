package com.example.demo.repository;

import com.example.demo.model.Like;
import com.example.demo.model.Artwork;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {

    Optional<Like> findByUserAndArtwork(User user, Artwork artwork);

    long countByArtwork(Artwork artwork);

    List<Like> findByUser(User user);
}