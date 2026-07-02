package com.itinerarytravel.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;

    @Column(columnDefinition = "TEXT")
    private String details;

    private LocalDateTime actionTime =
            LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    // Getters and Setters

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }

    public String getAction(){ return action; }

    public void setAction(String action){
        this.action=action;
    }

    public String getDetails(){
        return details;
    }

    public void setDetails(String details){
        this.details=details;
    }

    public LocalDateTime getActionTime(){
        return actionTime;
    }

    public void setActionTime(
            LocalDateTime actionTime){
        this.actionTime=actionTime;
    }

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user=user;
    }
}