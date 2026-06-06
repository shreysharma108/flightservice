package com.shrey.flightservice.model;

public class Booking {
    private final String bookingId;
    private final String flightNumber;
    private final String passengerName;
    private final int seatsBooked;

    public Booking(String bookingId, String flightNumber, String passengerName, int seatsBooked) {
        this.bookingId = bookingId;
        this.flightNumber = flightNumber;
        this.passengerName = passengerName;
        this.seatsBooked = seatsBooked;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }
}