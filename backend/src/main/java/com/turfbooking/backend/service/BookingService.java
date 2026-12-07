package com.turfbooking.backend.service;

import com.turfbooking.backend.model.Booking;
import com.turfbooking.backend.model.Slot;
import com.turfbooking.backend.repository.BookingRepository;
import com.turfbooking.backend.repository.SlotRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final SlotRepository slotRepository;

    public BookingService(BookingRepository bookingRepository, SlotRepository slotRepository){
        this.bookingRepository = bookingRepository;
        this.slotRepository = slotRepository;
    }

    public List<Booking> allBooking(){
        return bookingRepository.findAll();
    }

    @Transactional
    public Booking createBooking(Booking booking) {
        if(booking.getSlot() == null || booking.getSlot().getId() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Slot Not Fond");
        }
        Slot slot = slotRepository.findById(booking.getSlot().getId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "SLOT NOT FOUND"));
        if(slot.getStatus().equals("BOOKED")){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "SLOT IS ALREADY BOOKED");
        }
        slot.setStatus("BOOKED");
        booking.setSlot(slot);
        return bookingRepository.save(booking);
    }
}
