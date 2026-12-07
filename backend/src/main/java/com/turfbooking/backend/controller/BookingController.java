package com.turfbooking.backend.controller;

import com.turfbooking.backend.model.Booking;
import com.turfbooking.backend.service.BookingService;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }
    @GetMapping
    public List<Booking> getAllBookings(){
        return bookingService.allBooking();
    }

    @PostMapping
    public Booking create(@RequestBody Booking booking){
        return bookingService.createBooking(booking);
    }

    @DeleteMapping("/{id}")
    public void cancelBooking(@PathVariable Long id){
        bookingService.cancelBooking(id);
    }
}
