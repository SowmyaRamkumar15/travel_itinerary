package com.itinerarytravel.controller;

import com.itinerarytravel.service.AnalyticsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService service;

    @GetMapping("/users")
    public Long totalUsers(){

        return service.totalUsers();
    }

    @GetMapping("/trips")
    public Long totalTrips(){

        return service.totalTrips();
    }

}