package com.turfbooking.backend.controller;

import com.turfbooking.backend.dto.SlotRequest;
import com.turfbooking.backend.dto.SlotResponse;
import com.turfbooking.backend.model.Slot;
import com.turfbooking.backend.repository.SlotRepository;
import com.turfbooking.backend.service.SlotService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class SlotController {
    private final SlotRepository slotRepository;
    private final SlotService slotService;

    public SlotController(SlotRepository slotRepository, SlotService slotService){
        this.slotService = slotService;
        this.slotRepository = slotRepository;
    }

    @GetMapping("/available")
    public List<SlotResponse> getAvailableSlots(@RequestParam Long turfId , @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate slotDate){
        return slotService.getAvailableSlots(turfId, slotDate);
    }

    @GetMapping
    public List<Slot> getByTurf(@RequestParam Long turfId){
        return slotRepository.findByTurfId(turfId);
    }
    @PostMapping
    public SlotResponse create(@Valid @RequestBody SlotRequest slotRequest){
        return slotService.createSlot(slotRequest);
    }
}
