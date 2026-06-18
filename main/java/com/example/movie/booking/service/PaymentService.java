package com.example.movie.booking.service;

import com.example.movie.booking.entity.Payment;
import com.example.movie.booking.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepo;

    public Payment createPayment(Double amount){
        Payment payment =new Payment();
        payment.setAmount(amount);
        payment.setStatus("SUCCESS");
        payment.setPaymentId("PAY_" + System.currentTimeMillis());

        return paymentRepo.save(payment);
    }
}
