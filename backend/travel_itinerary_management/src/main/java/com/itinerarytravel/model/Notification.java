package com.itinerarytravel.model;

import com.itinerarytravel.enums.NotificationType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    private NotificationType type;

    private Boolean isRead=false;

    private LocalDateTime createdAt=
            LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    // Getters and Setters

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }

    public String getTitle(){ return title; }
    public void setTitle(String title){
        this.title=title;
    }

    public String getMessage(){
        return message;
    }

    public void setMessage(String message){
        this.message=message;
    }

    public NotificationType getType(){
        return type;
    }

    public void setType(NotificationType type){
        this.type=type;
    }

    public Boolean getIsRead(){
        return isRead;
    }

    public void setIsRead(Boolean isRead){
        this.isRead=isRead;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt=createdAt;
    }

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user=user;
    }
}