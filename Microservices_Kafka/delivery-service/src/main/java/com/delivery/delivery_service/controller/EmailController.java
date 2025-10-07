package com.delivery.delivery_service.controller;

import com.delivery.delivery_service.dto.EmailRequest;
import com.delivery.delivery_service.service.EmailProducer;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailProducer emailProducer;

    // Dependency Injection (Recommended)
//    private final EmailProducer emailProducer;
//    public EmailController(EmailProducer emailProducer){
//        this.emailProducer=emailProducer;
//    }

    @PostMapping("/send")
    public ResponseEntity<?> sendMail(@RequestBody EmailRequest emailRequest) throws JsonProcessingException {

        boolean response = emailProducer.sendEmailRequest(emailRequest);

        if (response){
            return new ResponseEntity<>("Email request in queued", HttpStatus.OK);
        } else{
            return new ResponseEntity<>("Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
