package com.shrey.flightservice;

import com.shrey.flightservice.dto.BookingRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FlightBookingOverbookingTests {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void testBookingBeyondCapacityFails() {
		// Given: "EK-303" is seeded with exactly 5 available seats on startup.
		String flightNumber = "EK-303";

		// 1. Fill up the flight to maximum capacity (Book 5 seats)
		BookingRequest validRequest = new BookingRequest();
		validRequest.setFlightNumber(flightNumber);
		validRequest.setPassengerName("Alice");
		validRequest.setSeatsBooked(5);

		ResponseEntity<String> firstResponse = restTemplate.postForEntity(
				"/api/bookings",
				validRequest,
				String.class
		);

		// Verify the initial booking succeeded
		assertThat(firstResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);

		// 2. When: Attempting to book 1 more seat when the flight is already full
		BookingRequest overbookRequest = new BookingRequest();
		overbookRequest.setFlightNumber(flightNumber);
		overbookRequest.setPassengerName("Bob");
		overbookRequest.setSeatsBooked(1);

		ResponseEntity<String> overbookResponse = restTemplate.postForEntity(
				"/api/bookings",
				overbookRequest,
				String.class
		);

		// Then: The API must reject it with a 400 Bad Request
		assertThat(overbookResponse.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		assertThat(overbookResponse.getBody()).contains("Not enough seats available");
	}
}