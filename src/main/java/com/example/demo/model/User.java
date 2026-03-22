package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    private String role; // USER or ARTIST

    private String tag;

    // 🔥 NEW FIELDS FOR ARTIST PROFILE
    private String artistType;   // Painter, Digital Artist, etc.
    private String experience;   // 2 years, 5 years
    private String bio;          // About artist
    private String portfolioLink;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL)
    private List<Artwork> artworks;

    @ManyToMany
    private List<User> followers;

    @ManyToMany(mappedBy = "followers")
    private List<User> following;

}