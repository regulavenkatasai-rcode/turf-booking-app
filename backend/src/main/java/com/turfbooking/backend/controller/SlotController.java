package com.turfbooking.backend.controller;

import com.turfbooking.backend.model.Slot;
import com.turfbooking.backend.model.Turf;
import com.turfbooking.backend.repository.SlotRepository;
import com.turfbooking.backend.repository.TurfRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class SlotController {
    private final SlotRepository slotRepository;
    private final TurfRepository turfRepository;

    public SlotController(SlotRepository slotRepository, TurfRepository turfRepository){
        this.slotRepository = slotRepository;
        this.turfRepository = turfRepository;
    }
    @GetMapping
    public List<Slot> getByTurf(@RequestParam Long turfId){
        return slotRepository.findByTurfId(turfId);
    }
    @PostMapping
    public Slot create(@RequestBody Slot slot){
        Turf turf = turfRepository.findById(slot.getTurf().getId()).orElseThrow(() -> new RuntimeException("Turf Not Found"));
        slot.setTurf(turf);
        return slotRepository.save(slot);
    }
}
