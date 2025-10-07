package com.delivery.delivery_service.service;

import com.delivery.delivery_service.dto.EmailRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmailProducer {

    @Autowired
    private KafkaTemplate<String, String>  kafkaTemplate;

    @Autowired
    private ObjectMapper emailObjectMapper;

    public boolean sendEmailRequest(EmailRequest emailRequest) throws JsonProcessingException {
        String message = emailObjectMapper.writeValueAsString(emailRequest);
        kafkaTemplate.send("send-email", message);
        System.out.println("📨 Email request sent to Kafka: " + message);
        return true;
    }
}
