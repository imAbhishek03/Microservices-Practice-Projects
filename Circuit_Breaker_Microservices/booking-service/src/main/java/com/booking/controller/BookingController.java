package com.booking.controller;

import com.booking.dto.BookingRequest;
import com.booking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    private BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createBooking(@RequestBody BookingRequest request) {
        String response = bookingService.bookHotel(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/test")
    public String test(){
        return "working";
    }
}
