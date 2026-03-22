package com.example.demo.dto;

public class NotificationDTO {

    private Long userId;
    private String message;
    private String type;
    private String timestamp;

    public NotificationDTO() {}

    public NotificationDTO(Long userId, String message, String type, String timestamp) {
        this.userId = userId;
        this.message = message;
        this.type = type;
        this.timestamp = timestamp;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}