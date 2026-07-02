package com.itinerarytravel.controller;

import com.itinerarytravel.model.Collaborator;
import com.itinerarytravel.service.CollaborationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/collaboration")
public class CollaborationController {

    @Autowired
    private CollaborationService service;

    @PostMapping
    public Collaborator save(
            @RequestBody Collaborator collaborator){

        return service.save(collaborator);
    }

    @GetMapping
    public List<Collaborator> getAll(){

        return service.getAll();
    }

}