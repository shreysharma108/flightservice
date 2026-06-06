package com.shrey.flightservice.model;

public class Flight {
    private final String flightNumber;
    private final int totalCapacity;
    private int availableSeats;

    public Flight(String flightNumber, int totalCapacity) {
        this.flightNumber = flightNumber;
        this.totalCapacity = totalCapacity;
        this.availableSeats = totalCapacity;
    }

    public String getFlightNumber() { return flightNumber; }
    public int getTotalCapacity() { return totalCapacity; }
    public int getAvailableSeats() { return availableSeats; }

    // Pure setter style, thread-safety will be handled externally
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}