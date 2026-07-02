package com.itinerarytravel.dto;

public class NotificationDTO {

    private Long userId;

    private String title;

    private String message;

    private String priority;

    public NotificationDTO() {
    }

    public NotificationDTO(Long userId,
                           String title,
                           String message,
                           String priority) {

        this.userId = userId;
        this.title = title;
        this.message = message;
        this.priority = priority;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}