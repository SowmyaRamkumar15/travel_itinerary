package com.itinerarytravel.controller;

import com.itinerarytravel.model.Booking;
import com.itinerarytravel.service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping
    public Booking save(
            @RequestBody Booking booking){

        return service.save(
                booking);
    }

    @GetMapping
    public List<Booking> getAll(){

        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id){

        service.delete(id);
    }

}