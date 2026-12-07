package com.turfbooking.backend.repository;

import com.turfbooking.backend.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SlotRepository extends JpaRepository<Slot,Long> {
    List<Slot> findByTurfId(Long turfId);
}
