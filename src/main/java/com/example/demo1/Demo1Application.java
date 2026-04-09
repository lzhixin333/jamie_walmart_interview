package com.example.demo1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*

Meeting Room Booking Service – Code Challenge
Build a Spring Boot REST application that manages meeting room bookings.
The service must support creating rooms and booking time slots for a room via REST endpoints.
A booking is valid only if its time range does not overlap with any existing booking for the same room;
adjacent bookings (end time equals the next start time) are allowed.
The system must behave correctly under concurrent requests—when multiple booking requests
arrive at the same time for the same room and time range, only one booking may succeed and
all others must fail with a conflict response.
The application should use clean separation between controllers and services,
return appropriate HTTP status codes (201, 409, 404, 400), and may use in-memory data structures for persistence.
Thread safety is a key requirement.
Bonus (optional): After each booking attempt (success or failure), publish a booking result event to Kafka
and optionally consume the event to simulate sending an email notification (logging is sufficient).
Bonus features are not required to complete the exercise but may be discussed or partially implemented if time allows.

*/

@SpringBootApplication
public class Demo1Application {

	public static void main(String[] args) {
		SpringApplication.run(Demo1Application.class, args);
	}

}
