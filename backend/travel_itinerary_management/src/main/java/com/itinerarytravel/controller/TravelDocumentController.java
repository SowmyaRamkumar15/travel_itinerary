package com.itinerarytravel.controller;

import com.itinerarytravel.model.TravelDocument;
import com.itinerarytravel.service.TravelDocumentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class TravelDocumentController {

    @Autowired
    private TravelDocumentService service;

    @PostMapping
    public TravelDocument save(
            @RequestBody TravelDocument document){

        return service.save(document);
    }

    @GetMapping
    public List<TravelDocument> getAll(){

        return service.getAll();
    }

}