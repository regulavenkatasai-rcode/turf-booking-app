package com.turfbooking.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BookingRequest {
    @NotNull(message = "Slot ID is required")
    Long slotId;
    @NotBlank(message = "Customer name is required")
    String customerName;
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "[6-9][0-9]{9}", message = "Invalid Phone number")
    String phone;
}
