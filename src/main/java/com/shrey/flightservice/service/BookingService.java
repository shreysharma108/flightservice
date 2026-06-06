package com.shrey.flightservice.service;

import com.shrey.flightservice.dto.BookingRequest;
import com.shrey.flightservice.model.Booking;
import com.shrey.flightservice.model.Flight;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BookingService {

    // Thread-safe maps for in-memory storage
    private final ConcurrentHashMap<String, Flight> flights = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Booking> bookings = new ConcurrentHashMap<>();

    /**
     * Seeds sample data on startup.
     */
    @PostConstruct
    public void seedFlights() {
        flights.put("AI-101", new Flight("AI-101", 50));
        flights.put("LH-202", new Flight("LH-202", 150));
        flights.put("EK-303", new Flight("EK-303", 5)); // Small flight to test overbooking easily
    }

    /**
     * Process booking with thread safety.
     */
    public Booking bookTicket(BookingRequest request) {
        // Validate inputs basic check
        if (request.getFlightNumber() == null || request.getPassengerName() == null || request.getSeatsBooked() <= 0) {
            throw new IllegalArgumentException("Invalid booking request data.");
        }

        // Fetch flight
        Flight flight = flights.get(request.getFlightNumber());
        if (flight == null) {
            throw new IllegalArgumentException("Flight " + request.getFlightNumber() + " not found.");
        }

        // Attempt reservation (This call internally handles thread synchronization safely per flight)
        boolean success = flight.reserveSeats(request.getSeatsBooked());
        if (!success) {
            throw new IllegalStateException("Booking failed: Not enough seats available on " + request.getFlightNumber());
        }

        // Generate and save booking record
        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(
                bookingId,
                flight.getFlightNumber(),
                request.getPassengerName(),
                request.getSeatsBooked()
        );

        bookings.put(bookingId, booking);
        return booking;
    }
}