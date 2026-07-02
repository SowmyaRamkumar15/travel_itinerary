package com.itinerarytravel.controller;

import com.itinerarytravel.model.Itinerary;
import com.itinerarytravel.service.ItineraryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/itinerary")
public class ItineraryController {

    @Autowired
    private ItineraryService service;

    @PostMapping
    public Itinerary create(
            @RequestBody Itinerary itinerary){

        return service.save(
                itinerary);
    }

    @GetMapping
    public List<Itinerary> getAll(){

        return service.getAll();
    }

    @GetMapping("/{id}")
    public Itinerary getById(
            @PathVariable Long id){

        return service.getById(id)
                .orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id){

        service.delete(id);
    }

}