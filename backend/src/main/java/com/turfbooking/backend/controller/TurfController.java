package com.turfbooking.backend.controller;

import com.turfbooking.backend.model.Turf;
import com.turfbooking.backend.repository.TurfRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turfs")
public class TurfController {
    private final TurfRepository turfRepository;

    public TurfController(TurfRepository turfRepository) {
        this.turfRepository = turfRepository;
    }
    @GetMapping
    public List<Turf> getAll(){
        return turfRepository.findAll();
    }
    @PostMapping
    public Turf create(@RequestBody Turf turf){
        return turfRepository.save(turf);
    }
}
