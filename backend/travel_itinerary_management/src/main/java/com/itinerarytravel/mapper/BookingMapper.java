package com.itinerarytravel.mapper;

import com.itinerarytravel.dto.request.BookingRequest;
import com.itinerarytravel.dto.response.BookingResponse;
import com.itinerarytravel.enums.BookingType;
import com.itinerarytravel.model.Booking;

public class BookingMapper {

    private BookingMapper() {
    }

    public static Booking toEntity(BookingRequest request) {

        Booking booking = new Booking();

        booking.setBookingType(
                BookingType.valueOf(request.getBookingType().toUpperCase()));

        booking.setProviderName(
                request.getProviderName());

        booking.setBookingDate(
                request.getBookingDate().atStartOfDay());

        booking.setBookingReference(
                request.getConfirmationNumber());

        booking.setCost(
                request.getAmount());

        return booking;
    }

    public static BookingResponse toResponse(Booking booking) {

        BookingResponse response = new BookingResponse();

        response.setId(
                booking.getId());

        response.setBookingType(
                booking.getBookingType().name());

        response.setProviderName(
                booking.getProviderName());

        response.setConfirmationNumber(
                booking.getBookingReference());

        response.setBookingDate(
                booking.getBookingDate());

        response.setAmount(
                booking.getCost());

        response.setStatus(
                booking.getStatus().name());

        return response;
    }
}