package com.shrey.flightservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BookingRequest {

    @NotBlank(message = "Flight number is required.")
    private String flightNumber;

    @NotBlank(message = "Passenger name is required.")
    private String passengerName;

    @NotNull(message = "Seats booked quantity is required.")
    @Min(value = 1, message = "You must book at least 1 seat.")
    private Integer seatsBooked;

    // Getters and Setters
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public Integer getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(Integer seatsBooked) { this.seatsBooked = seatsBooked; }
}