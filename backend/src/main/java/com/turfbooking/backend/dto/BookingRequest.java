package com.turfbooking.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BookingRequest {
    Long slotId;
    String customerName;
    String phone;
}
