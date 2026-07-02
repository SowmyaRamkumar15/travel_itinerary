package com.itinerarytravel.repository;

import com.itinerarytravel.model.Collaborator;
import com.itinerarytravel.model.Itinerary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CollaboratorRepository
        extends JpaRepository<Collaborator,Long> {

    List<Collaborator> findByItinerary(
            Itinerary itinerary);

}