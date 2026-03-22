package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.stereotype.Service;

@Service
public class TagService {

    public String assignTag(int score) {

        if (score > 1000) return "🌠 Legendary Visionary";
        if (score > 500) return "👑 Elite Creator";
        if (score > 200) return "🔥 Rising Visionary";

        return "✨ Emerging Artist";
    }
}