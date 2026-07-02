package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.Booking;
import com.itinerarytravel.repository.BookingRepository;
import com.itinerarytravel.service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl
        implements BookingService {

    @Autowired
    private BookingRepository repository;

    @Override
    public Booking save(
            Booking booking){

        return repository.save(
                booking);
    }

    @Override
    public List<Booking> getAll(){

        return repository.findAll();
    }

    @Override
    public Optional<Booking>
    getById(Long id){

        return repository.findById(id);
    }

    @Override
    public void delete(Long id){

        repository.deleteById(id);

    }

}