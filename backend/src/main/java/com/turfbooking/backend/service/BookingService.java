package com.turfbooking.backend.service;

import com.turfbooking.backend.dto.BookingRequest;
import com.turfbooking.backend.dto.BookingResponse;
import com.turfbooking.backend.model.Booking;
import com.turfbooking.backend.model.Slot;
import com.turfbooking.backend.repository.BookingRepository;
import com.turfbooking.backend.repository.SlotRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final SlotRepository slotRepository;

    public BookingService(BookingRepository bookingRepository, SlotRepository slotRepository){
        this.bookingRepository = bookingRepository;
        this.slotRepository = slotRepository;
    }

    public List<BookingResponse> allBooking(){
        List<Booking> allBookings = bookingRepository.findAll();
        List<BookingResponse> allBookingsList = new ArrayList<>();
        for(Booking booking : allBookings){
            allBookingsList.add(mapToResponse(booking));
        }
        return allBookingsList;
    }

    @Transactional
    public BookingResponse createBooking(BookingRequest bookingRequest) {
        if(bookingRequest.getSlotId() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Slot ID Not Fond");
        }
        Slot slot = slotRepository.findById(bookingRequest.getSlotId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "SLOT NOT FOUND"));
        if(slot.getStatus().equals("BOOKED")){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "SLOT IS ALREADY BOOKED");
        }
        slot.setStatus("BOOKED");
        Booking booking = new Booking();
        booking.setSlot(slot);
        booking.setPhone(bookingRequest.getPhone());
        booking.setCustomerName(bookingRequest.getCustomerName());
        bookingRepository.save(booking);
        return mapToResponse(booking);
    }
    @Transactional
    public void cancelBooking(Long id){
        Booking booking = bookingRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking ID Not Found"));
        booking.getSlot().setStatus("AVAILABLE");
        bookingRepository.delete(booking);
    }

    private BookingResponse mapToResponse(Booking booking){
        BookingResponse bookingResponse = new BookingResponse();
        bookingResponse.setSlotId(booking.getSlot().getId());
        bookingResponse.setCreatedAt(booking.getCreatedAt());
        bookingResponse.setCustomerName(booking.getCustomerName());
        bookingResponse.setPhone(booking.getPhone());
        bookingResponse.setId(booking.getId());
        bookingResponse.setEndTime(booking.getSlot().getEndTime());
        bookingResponse.setStartTime(booking.getSlot().getStartTime());
        bookingResponse.setSlotDate(booking.getSlot().getSlotDate());

        return bookingResponse;
    }
}
