package com.turfbooking.backend.repository;

import com.turfbooking.backend.model.Turf;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TurfRepository extends JpaRepository<Turf, Long> {}
