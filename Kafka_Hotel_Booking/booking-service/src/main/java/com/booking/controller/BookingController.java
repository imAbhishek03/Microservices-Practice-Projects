package com.booking.controller;

//import com.booking.dto.BookingEvent;
import com.booking.entity.Booking;
import com.booking.repository.BookingRepository;
import com.booking.service.BookingProducer;
import com.common.dto.BookingEvent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingRepository repo;
    private final BookingProducer producer;

    public BookingController(BookingRepository repo, BookingProducer producer) {
        this.repo = repo;
        this.producer = producer;
    }

    @PostMapping
    public Booking create(@RequestBody Booking booking) {
        booking.setStatus("PENDING");
        Booking saved = repo.save(booking);

        BookingEvent event = BookingEvent.builder()
                .bookingId(saved.getId())
                .customerName(saved.getCustomerName())
                .rooms(saved.getRooms())
                .checkIn(saved.getCheckIn())
                .checkOut(saved.getCheckOut())
                .build();

        producer.publishBookingCreated(event);

        System.out.println("---------- booking.created ---------- topic send--------------");

        return saved;
    }
}
