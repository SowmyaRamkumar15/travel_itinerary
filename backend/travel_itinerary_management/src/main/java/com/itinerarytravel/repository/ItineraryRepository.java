package com.itinerarytravel.repository;

import com.itinerarytravel.model.Itinerary;
import com.itinerarytravel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItineraryRepository
        extends JpaRepository<Itinerary,Long> {

    List<Itinerary> findByUser(User user);

    List<Itinerary> findByDestination(
            String destination);

}