package com.payment.consumer;

import com.common.dto.BookingEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PaymentConsumer {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final Random random = new Random();

    public PaymentConsumer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "inventory.reserved", groupId = "payment-service")
    public void processPayment(BookingEvent event) {

        System.out.println("---------- inventory.reserved ---------- topic recieved--------------");

        boolean success = random.nextBoolean(); // simulate success/failure

        if (success) {
            kafkaTemplate.send("booking.confirmed", event);
            System.out.println("---------- booking.confirmed ---------- topic send--------------");
        } else {
            kafkaTemplate.send("booking.failed", event);
            System.out.println("---------- booking.failed ---------- topic send--------------");
        }
    }
}

