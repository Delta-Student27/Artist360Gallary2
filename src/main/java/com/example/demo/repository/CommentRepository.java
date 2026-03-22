package com.example.demo.repository;

import com.example.demo.model.Comment;
import com.example.demo.model.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByArtwork(Artwork artwork);
}