package com.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingEvent {
    private Long bookingId;
    private String customerName;
    private int rooms;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private String status; // CREATED, RESERVED, CONFIRMED, FAILED
}

