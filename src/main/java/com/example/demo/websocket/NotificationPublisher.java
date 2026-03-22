package com.example.demo.websocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationPublisher {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public void send(Long userId, Object payload) {
        messagingTemplate.convertAndSend(
                "/topic/notifications/" + userId,
                payload
        );
    }
}