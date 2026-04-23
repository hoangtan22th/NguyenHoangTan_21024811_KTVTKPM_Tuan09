package com.example.payment.service;

import com.example.payment.model.PaymentRequest;
import com.example.payment.model.PaymentResponse;
import com.example.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.UUID;
import java.util.Random;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    private final Random random = new Random();

    public PaymentResponse processPayment(PaymentRequest request) {
        String transactionId = UUID.randomUUID().toString();
        boolean isSuccess = random.nextDouble() < 0.7;

        PaymentResponse response = new PaymentResponse();
        response.setTransactionId(transactionId);
        
        if (isSuccess) {
            response.setStatus("SUCCESS");
            response.setMessage("Payment processed successfully for booking: " + request.getBookingId());
        } else {
            response.setStatus("FAILED");
            response.setMessage("Payment failed.");
        }
        
        return paymentRepository.save(response);
    }
}
