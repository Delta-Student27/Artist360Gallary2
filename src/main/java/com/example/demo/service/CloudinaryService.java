package com.example.demo.service;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CloudinaryService {

    @Autowired
    private Cloudinary cloudinary;

    public String uploadFile(byte[] fileBytes) {
        try {
            Map uploadResult = cloudinary.uploader().upload(fileBytes, Map.of());
            return uploadResult.get("url").toString();
        } catch (Exception e) {
            throw new RuntimeException("Upload failed");
        }
    }
}