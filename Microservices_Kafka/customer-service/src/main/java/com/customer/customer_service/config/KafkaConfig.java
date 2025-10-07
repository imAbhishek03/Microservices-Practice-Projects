package com.customer.customer_service.config;

import com.customer.customer_service.dto.EmailRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@Configuration
public class KafkaConfig {

    private final Logger LOGGER = LoggerFactory.getLogger(KafkaConfig.class);

    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private ObjectMapper emailObjectMapper;

    @KafkaListener(topics = "location-update-topic", groupId = "group-1")
    public void updateLocation(String value){

        LOGGER.info(value);
    }

    @KafkaListener(topics = "send-email", groupId = "email-group")
    public void emailConsume(String message) throws JsonProcessingException {
        EmailRequest emailRequest = emailObjectMapper.readValue(message, EmailRequest.class);

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(emailRequest.getTo());
        mailMessage.setSubject(emailRequest.getSubject());
        mailMessage.setText(emailRequest.getBody());

        javaMailSender.send(mailMessage);
        System.out.println("✅ Email sent to: " + emailRequest.getTo());
    }

}
