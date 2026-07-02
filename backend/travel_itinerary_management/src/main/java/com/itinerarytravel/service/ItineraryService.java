package com.itinerarytravel.service;

import com.itinerarytravel.model.Itinerary;

import java.util.List;
import java.util.Optional;

public interface ItineraryService {

    Itinerary save(Itinerary itinerary);

    List<Itinerary> getAll();

    Optional<Itinerary> getById(Long id);

    void delete(Long id);

}