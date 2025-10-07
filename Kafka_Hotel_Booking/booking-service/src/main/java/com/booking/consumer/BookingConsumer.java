package com.booking.consumer;

import com.booking.repository.BookingRepository;
import com.common.dto.BookingEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class BookingConsumer {
    private final BookingRepository repo;

    public BookingConsumer(BookingRepository repo) {
        this.repo = repo;
    }

    @KafkaListener(topics = {"booking.confirmed", "booking.failed"}, groupId = "booking-service")
    public void handleStatusUpdate(BookingEvent event, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        repo.findById(event.getBookingId()).ifPresent(b -> {
            if (topic.equals("booking.confirmed")) b.setStatus("CONFIRMED");
            else b.setStatus("FAILED");
            repo.save(b);
        });
    }
}
