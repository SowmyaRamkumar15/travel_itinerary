package com.itinerarytravel.controller;

import com.itinerarytravel.model.Notification;
import com.itinerarytravel.service.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @GetMapping
    public List<Notification> getAll(){

        return service.getAll();
    }

}