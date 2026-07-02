package com.itinerarytravel.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionToken;

    private String deviceInfo;

    private String ipAddress;

    private LocalDateTime loginTime =
            LocalDateTime.now();

    private LocalDateTime logoutTime;

    private Boolean active=true;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    // Getters and Setters

    public Long getId(){ return id; }

    public void setId(Long id){
        this.id=id;
    }

    public String getSessionToken(){
        return sessionToken;
    }

    public void setSessionToken(
            String sessionToken){
        this.sessionToken=sessionToken;
    }

    public String getDeviceInfo(){
        return deviceInfo;
    }

    public void setDeviceInfo(
            String deviceInfo){
        this.deviceInfo=deviceInfo;
    }

    public String getIpAddress(){
        return ipAddress;
    }

    public void setIpAddress(
            String ipAddress){
        this.ipAddress=ipAddress;
    }

    public LocalDateTime getLoginTime(){
        return loginTime;
    }

    public void setLoginTime(
            LocalDateTime loginTime){
        this.loginTime=loginTime;
    }

    public LocalDateTime getLogoutTime(){
        return logoutTime;
    }

    public void setLogoutTime(
            LocalDateTime logoutTime){
        this.logoutTime=logoutTime;
    }

    public Boolean getActive(){
        return active;
    }

    public void setActive(Boolean active){
        this.active=active;
    }

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user=user;
    }
}