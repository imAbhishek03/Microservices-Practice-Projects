package com.booking.service;

import com.common.dto.BookingEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BookingProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public BookingProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishBookingCreated(BookingEvent event) {
        kafkaTemplate.send("booking.created", event);
    }
}
