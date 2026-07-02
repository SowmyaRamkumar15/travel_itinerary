package com.itinerarytravel.controller;

import com.itinerarytravel.model.Destination;
import com.itinerarytravel.service.DestinationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destination")
public class DestinationController {

    @Autowired
    private DestinationService service;

    @PostMapping
    public Destination save(
            @RequestBody Destination destination){

        return service.save(destination);
    }

    @GetMapping
    public List<Destination> getAll(){

        return service.getAll();
    }

}