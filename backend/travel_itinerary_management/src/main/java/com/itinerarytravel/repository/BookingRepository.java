package com.itinerarytravel.repository;

import com.itinerarytravel.model.Booking;
import com.itinerarytravel.model.Itinerary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository
        extends JpaRepository<Booking,Long> {

    List<Booking> findByItinerary(
            Itinerary itinerary);

}