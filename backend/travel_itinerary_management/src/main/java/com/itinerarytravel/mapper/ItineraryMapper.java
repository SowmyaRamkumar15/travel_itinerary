package com.itinerarytravel.mapper;

import com.itinerarytravel.dto.request.ItineraryRequest;
import com.itinerarytravel.dto.response.ItineraryResponse;
import com.itinerarytravel.model.Itinerary;

import java.math.BigDecimal;

public class ItineraryMapper {

    private ItineraryMapper() {
    }

    public static Itinerary toEntity(ItineraryRequest request) {

        Itinerary itinerary = new Itinerary();

        itinerary.setTitle(request.getTitle());

        itinerary.setDestination(request.getDestination());

        itinerary.setStartDate(request.getStartDate());

        itinerary.setEndDate(request.getEndDate());

        itinerary.setDescription(request.getDescription());

        itinerary.setBudget(
                BigDecimal.valueOf(request.getBudget()));

        return itinerary;
    }

    public static ItineraryResponse toResponse(Itinerary itinerary) {

        ItineraryResponse response = new ItineraryResponse();

        response.setId(itinerary.getId());

        response.setTitle(itinerary.getTitle());

        response.setDestination(itinerary.getDestination());

        response.setStartDate(itinerary.getStartDate());

        response.setEndDate(itinerary.getEndDate());

        response.setDescription(itinerary.getDescription());

        response.setBudget(
                itinerary.getBudget().doubleValue());

        response.setStatus(
                itinerary.getStatus().name());

        return response;
    }
}