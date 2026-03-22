package com.example.demo.controller;

import com.example.demo.model.Comment;
import com.example.demo.model.Artwork;
import com.example.demo.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin("*")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // ✅ Add comment
    @PostMapping
    public Comment add(@RequestBody Comment comment) {
        return commentService.addComment(comment);
    }

    // ✅ Get comments for artwork
    @PostMapping("/artwork")
    public List<Comment> get(@RequestBody Artwork artwork) {
        return commentService.getComments(artwork);
    }
}