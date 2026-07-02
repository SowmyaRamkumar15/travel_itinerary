package com.itinerarytravel.service.impl;

import com.itinerarytravel.repository.UserRepository;
import com.itinerarytravel.repository.ItineraryRepository;
import com.itinerarytravel.service.AnalyticsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsServiceImpl
implements AnalyticsService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ItineraryRepository itineraryRepository;

    @Override
    public Long totalUsers(){

        return userRepository.count();

    }

    @Override
    public Long totalTrips(){

        return itineraryRepository.count();

    }

}