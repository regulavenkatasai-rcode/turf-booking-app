package com.turfbooking.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class SlotRequest {
    @NotNull(message = "Turf ID Needed")
    Long turfId;
    @NotNull(message = "Date is Required")
    LocalDate slotDate;
    @NotNull(message = "Start Time is Required")
    LocalTime startTime;
    @NotNull(message = "End Time is Required")
    LocalTime endTime;
}
