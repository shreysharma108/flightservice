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

    public String getFlightNumber() {
        return flightNumber;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public synchronized int getAvailableSeats() {
        return availableSeats;
    }

    /**
     * Attempts to reserve seats safely.
     * Synchronized at the object level to prevent race conditions on a single flight.
     */
    public synchronized boolean reserveSeats(int seatsToBook) {
        if (seatsToBook <= 0) {
            return false;
        }
        if (this.availableSeats >= seatsToBook) {
            this.availableSeats -= seatsToBook;
            return true;
        }
        return false; // Not enough seats available (prevents overbooking)
    }
}