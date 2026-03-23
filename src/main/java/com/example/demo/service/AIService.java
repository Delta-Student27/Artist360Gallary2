//package com.example.demo.service;
//
//import org.springframework.ai.chat.ChatClient;
//import org.springframework.beans.factory.annotation.*;
//import org.springframework.stereotype.Service;
//import org.springframework.ai.openai.OpenAiChatModel;
//
//@Service
//public class AIService {
//
//    @Autowired
//    private ChatClient chatClient;
//
//    public String explainArtwork(String description) {
//        return chatClient.prompt()
//                .user("Explain this artwork: " + description)
//                .call()
//                .content();
//    }
//
//    public String generateTags(String description) {
//        return chatClient.prompt()
//                .user("Generate tags for this artwork: " + description)
//                .call()
//                .content();
//    }
//}