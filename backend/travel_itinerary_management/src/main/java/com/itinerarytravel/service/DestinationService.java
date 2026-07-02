package com.itinerarytravel.service;

import com.itinerarytravel.model.Destination;
import java.util.List;
import java.util.Optional;

public interface DestinationService {

    Destination save(Destination destination);

    List<Destination> getAll();

    Optional<Destination> getById(Long id);

    void delete(Long id);

}