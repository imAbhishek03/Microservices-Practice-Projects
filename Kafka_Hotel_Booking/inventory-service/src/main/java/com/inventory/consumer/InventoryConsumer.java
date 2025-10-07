package com.inventory.consumer;

import com.common.dto.BookingEvent;
import com.inventory.entity.RoomInventory;
import com.inventory.repository.RoomInventoryRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {
    private final RoomInventoryRepository repo;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public InventoryConsumer(RoomInventoryRepository repo, KafkaTemplate<String, Object> kafkaTemplate) {
        this.repo = repo;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "booking.created", groupId = "inventory-service")
    public void handleBooking(BookingEvent event) {

        System.out.println("---------- booking.created ---------- topic recieved--------------");

        RoomInventory inventory = repo.findById(1L)
                .orElseGet(() -> repo.save(RoomInventory.builder().available(10).build()));

        if (inventory.getAvailable() >= event.getRooms()) {
            inventory.setAvailable(inventory.getAvailable() - event.getRooms());
            repo.save(inventory);
            kafkaTemplate.send("inventory.reserved", event);
            System.out.println("---------- inventory.reserved ---------- topic send--------------");
        } else {
            kafkaTemplate.send("booking.failed", event);
            System.out.println("---------- booking.failed ---------- topic send--------------");
        }
    }
}

