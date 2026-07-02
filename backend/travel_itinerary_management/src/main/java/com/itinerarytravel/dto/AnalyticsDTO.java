package com.itinerarytravel.dto;

public class AnalyticsDTO {

    private long totalUsers;

    private long totalItineraries;

    private long totalBookings;

    private long totalDestinations;

    public AnalyticsDTO() {
    }

    public AnalyticsDTO(long totalUsers,
                        long totalItineraries,
                        long totalBookings,
                        long totalDestinations) {

        this.totalUsers = totalUsers;
        this.totalItineraries = totalItineraries;
        this.totalBookings = totalBookings;
        this.totalDestinations = totalDestinations;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalItineraries() {
        return totalItineraries;
    }

    public void setTotalItineraries(long totalItineraries) {
        this.totalItineraries = totalItineraries;
    }

    public long getTotalBookings() {
        return totalBookings;
    }

    public void setTotalBookings(long totalBookings) {
        this.totalBookings = totalBookings;
    }

    public long getTotalDestinations() {
        return totalDestinations;
    }

    public void setTotalDestinations(long totalDestinations) {
        this.totalDestinations = totalDestinations;
    }
}