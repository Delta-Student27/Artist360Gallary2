package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    private String role; // USER or ARTIST

    private String tag;

    // Artist profile fields
    private String artistType;
    private String experience;
    private String bio;
    private String portfolioLink;

    // Ignore artworks in JSON to avoid huge payload
    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Artwork> artworks;

    // Followers: ignore in JSON to prevent recursion
    @ManyToMany
    @JsonIgnore
    private List<User> followers;

    // Following: ignore in JSON to prevent recursion
    @ManyToMany(mappedBy = "followers", fetch = FetchType.EAGER)
    @JsonIgnore
    private List<User> following;

    // ---------------- Getters & Setters ----------------

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getArtistType() { return artistType; }
    public void setArtistType(String artistType) { this.artistType = artistType; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getPortfolioLink() { return portfolioLink; }
    public void setPortfolioLink(String portfolioLink) { this.portfolioLink = portfolioLink; }

    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }

    public List<User> getFollowers() { return followers; }
    public void setFollowers(List<User> followers) { this.followers = followers; }

    public List<User> getFollowing() { return following; }
    public void setFollowing(List<User> following) { this.following = following; }
}