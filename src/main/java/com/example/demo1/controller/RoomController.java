package com.example.demo1.controller;

import com.example.demo1.entity.Booking;
import com.example.demo1.entity.Room;
import com.example.demo1.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor

public class RoomController {
    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<Room> createRoom(@RequestBody Map<String, String> body) {
        Room room = bookingService.createRoom(body.get("name"));
        return new ResponseEntity<>(room, HttpStatus.CREATED);
    }

    @PostMapping("{roomId}/bookings")
    public ResponseEntity<Booking> bookRoom(@PathVariable Long roomId, @RequestBody Map<String, String> body) {
        LocalDateTime start = LocalDateTime.parse(body.get("startTime"));
        LocalDateTime end = LocalDateTime.parse(body.get("endTime"));
        Booking booking = bookingService.bookRoom(roomId, start, end);
        return new ResponseEntity<>(booking, HttpStatus.CREATED);
    }

}




