package com.example.demo1.service;

import com.example.demo1.entity.Booking;
import com.example.demo1.entity.Room;
import com.example.demo1.repository.BookingRepository;
import com.example.demo1.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public Room createRoom(String name) {
        Room room = new Room();
        room.setName(name);
        return roomRepository.save(room);
    }

    @Transactional
    public Booking bookRoom(Long roomId, LocalDateTime start, LocalDateTime end) {
        // check validation time
        if (start.isAfter(end) || start.isEqual(end)) {
            throw new RuntimeException("400: Start time should be early than End time");
        }
        Room room = roomRepository.findById(roomId).orElseThrow(() -> new RuntimeException("404: Room not found"));
        //check overlap
        List<Booking> existing = bookingRepository.findByRoomId(roomId);
        boolean overlap = existing.stream().anyMatch((b ->
                start.isBefore(b.getEndTime()) && end.isAfter(b.getStartTime())));

        if (overlap) {
            throw new RuntimeException("409: Conflict -> Room is already booked");
        }

        // no overlap
        Booking booking = new Booking();
        booking.setRoomId(roomId);
        booking.setStartTime(start);
        booking.setEndTime(end);
        return bookingRepository.save(booking);

    }

}







