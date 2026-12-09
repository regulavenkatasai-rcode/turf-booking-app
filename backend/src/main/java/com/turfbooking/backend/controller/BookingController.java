package com.turfbooking.backend.controller;

import com.turfbooking.backend.dto.BookingRequest;
import com.turfbooking.backend.dto.BookingResponse;
import com.turfbooking.backend.model.Booking;
import com.turfbooking.backend.service.BookingService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }
    @GetMapping
    public List<BookingResponse> getAllBookings(){
        return bookingService.allBooking();
    }

    @PostMapping
    public BookingResponse create(@Valid @RequestBody BookingRequest bookingRequest){
        return bookingService.createBooking(bookingRequest);
    }

    @DeleteMapping("/{id}")
    public void cancelBooking(@PathVariable Long id){
        bookingService.cancelBooking(id);
    }
}
