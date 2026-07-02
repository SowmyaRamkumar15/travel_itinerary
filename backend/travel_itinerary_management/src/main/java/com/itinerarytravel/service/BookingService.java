package com.itinerarytravel.service;

import com.itinerarytravel.model.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingService {

    Booking save(Booking booking);

    List<Booking> getAll();

    Optional<Booking> getById(Long id);

    void delete(Long id);

}