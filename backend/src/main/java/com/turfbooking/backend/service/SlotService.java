package com.turfbooking.backend.service;

import com.turfbooking.backend.dto.SlotRequest;
import com.turfbooking.backend.dto.SlotResponse;
import com.turfbooking.backend.model.Slot;
import com.turfbooking.backend.model.Turf;
import com.turfbooking.backend.repository.SlotRepository;
import com.turfbooking.backend.repository.TurfRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SlotService {
    SlotRepository slotRepository;
    TurfRepository turfRepository;

    public SlotService(SlotRepository slotRepository, TurfRepository turfRepository){
     this.slotRepository = slotRepository;
     this.turfRepository = turfRepository;
    }
    public List<SlotResponse> getAvailableSlots(Long turfId, LocalDate date){
        if(!slotRepository.existsById(turfId)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Turf ID does not Exist");
        }
        List<Slot> availableSlots = slotRepository.findByTurfIdAndSlotDateAndStatusOrderByStartTimeAsc(turfId, date, "AVAILABLE");

        List<SlotResponse> responses = new ArrayList<>();
        for(Slot slot : availableSlots){
            SlotResponse slotResponse = mapToResponse(slot);
            responses.add(slotResponse);
        }
        return responses;
    }
    @Transactional
    public SlotResponse createSlot(SlotRequest slotRequest){
        Turf turf = turfRepository.findById(slotRequest.getTurfId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Turf ID not found"));
        if(!slotRequest.getEndTime().isAfter(slotRequest.getStartTime())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End time must be after start time");
        }
        Slot slot = new Slot();
        slot.setTurf(turf);
        slot.setSlotDate(slotRequest.getSlotDate());
        slot.setStartTime(slotRequest.getStartTime());
        slot.setEndTime(slotRequest.getEndTime());
        slotRepository.save(slot);
        return mapToResponse(slot);
    }

    public SlotResponse mapToResponse(Slot slot){
        SlotResponse slotResponse = new SlotResponse();
        slotResponse.setSlotDate(slot.getSlotDate());
        slotResponse.setStatus(slot.getStatus());
        slotResponse.setEndTime(slot.getEndTime());
        slotResponse.setStartTime(slot.getStartTime());
        slotResponse.setId(slot.getId());
        return slotResponse;
    }
}
