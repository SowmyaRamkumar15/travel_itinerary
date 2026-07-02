package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.Itinerary;
import com.itinerarytravel.repository.ItineraryRepository;
import com.itinerarytravel.service.ItineraryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItineraryServiceImpl
        implements ItineraryService {

    @Autowired
    private ItineraryRepository repository;

    @Override
    public Itinerary save(
            Itinerary itinerary){

        return repository.save(
                itinerary);
    }

    @Override
    public List<Itinerary> getAll(){

        return repository.findAll();
    }

    @Override
    public Optional<Itinerary>
    getById(Long id){

        return repository.findById(id);
    }

    @Override
    public void delete(Long id){

        repository.deleteById(id);

    }

}