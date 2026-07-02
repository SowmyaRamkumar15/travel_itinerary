package com.itinerarytravel.controller;

import com.itinerarytravel.model.Activity;
import com.itinerarytravel.service.ActivityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {

    @Autowired
    private ActivityService service;

    @PostMapping
    public Activity save(
            @RequestBody Activity activity){

        return service.save(activity);
    }

    @GetMapping
    public List<Activity> getAll(){

        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id){

        service.delete(id);
    }

}