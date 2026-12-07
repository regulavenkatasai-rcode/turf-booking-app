package com.turfbooking.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "slots",
        uniqueConstraints = @UniqueConstraint(columnNames = {"turf_id", "slot_date", "start_time"}))
@Getter
@Setter
public class Slot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "turf_id")
    private Turf turf;

    private LocalDate slotDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String status = "AVAILABLE";

}
