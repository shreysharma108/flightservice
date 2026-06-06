# Owner: Shrey Sharma
# Flight Ticket Booking API

A lightweight, single-instance Spring Boot REST API for an in-memory flight ticket booking system.

## How to Run the Service
1. Ensure you have Java 17 installed.
2. Open the project folder in your terminal or IDE.
3. Run the application using the play button above or using Maven:
   ```bash
   ./mvnw spring-boot:run
4. run the integration test to validate the booking behavior:
   ```bash
   ./mvnw test
   
5. Sample request and response -
   {
    "flightNumber": "AI-101",
   "passengerName": "John Doe",
   "seatsBooked": 2
   }

   response -
   {
   "bookingId": "c0a8016b-8fa2-11ee-b962-0242ac120002",
   "flightNumber": "AI-101",
   "passengerName": "John Doe",
   "seatsBooked": 2
   }


6. 1. add unit test cases to increase the code coverage
   2. add a global exception handler for uniform error messages
   3. add slf4j logging
   4. add a redis lock instead of the primitive synchronized keyword to maintaining thread safety
   5. add idempotency to prevent accidental double booking

7. Manual improvements made -
   1. Fixed pom.xml dependency mismatch
   2. Keeping in mind single responsibility and open closed princple, i modified the "Flight" model class to remove the business logic.
   3. Using Jakarta for API validation in the DTO and controller class.