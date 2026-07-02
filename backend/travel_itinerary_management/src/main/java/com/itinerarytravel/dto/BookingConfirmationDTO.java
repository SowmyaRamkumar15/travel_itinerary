package com.itinerarytravel.dto;

public class BookingConfirmationDTO {

    private Long bookingId;

    private String bookingReference;

    private String providerName;

    private String confirmationDetails;

    public BookingConfirmationDTO() {
    }

    public BookingConfirmationDTO(Long bookingId,
                                  String bookingReference,
                                  String providerName,
                                  String confirmationDetails) {

        this.bookingId = bookingId;
        this.bookingReference = bookingReference;
        this.providerName = providerName;
        this.confirmationDetails = confirmationDetails;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    public void setBookingReference(String bookingReference) {
        this.bookingReference = bookingReference;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getConfirmationDetails() {
        return confirmationDetails;
    }

    public void setConfirmationDetails(String confirmationDetails) {
        this.confirmationDetails = confirmationDetails;
    }
}