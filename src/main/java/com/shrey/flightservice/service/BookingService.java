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

    private final ConcurrentHashMap<String, Flight> flights = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Booking> bookings = new ConcurrentHashMap<>();

    @PostConstruct
    public void seedFlights() {
        flights.put("AI-101", new Flight("AI-101", 50));
        flights.put("LH-202", new Flight("LH-202", 150));
        flights.put("EK-303", new Flight("EK-303", 5)); // Small flight to test overbooking easily
    }

    public Booking bookTicket(BookingRequest request) {
        Flight flight = flights.get(request.getFlightNumber());
        if (flight == null) {
            throw new IllegalArgumentException("Flight " + request.getFlightNumber() + " not found.");
        }

        // Apply Thread-Safety by synchronizing on the specific flight instance
        // Satisfies SOLID principles by keeping locking policies isolated inside the Service boundary
        synchronized (flight) {
            if (flight.getAvailableSeats() < request.getSeatsBooked()) {
                throw new IllegalStateException("Booking failed: Not enough seats available on " + request.getFlightNumber());
            }

            // Deduct seats
            flight.setAvailableSeats(flight.getAvailableSeats() - request.getSeatsBooked());
        }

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