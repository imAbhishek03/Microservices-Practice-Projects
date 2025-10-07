package com.booking.service;

import com.booking.client.PaymentClient;
import com.booking.dto.BookingRequest;
import com.booking.dto.PaymentRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private PaymentClient paymentClient;

    public BookingService(PaymentClient paymentClient) {
        this.paymentClient = paymentClient;
    }

    @CircuitBreaker(name = "paymentServiceCB", fallbackMethod = "paymentFallback")
    public String bookHotel(BookingRequest request) {
        System.out.println("inside booking service");
        return paymentClient.processPayment(new PaymentRequest(request.getUserId(), request.getAmount()));
    }

    // Fallback if payment service fails
    public String paymentFallback(BookingRequest request, Throwable ex) {
        return "⚠️ Payment Service is currently unavailable. Please try again later!";
    }
}
