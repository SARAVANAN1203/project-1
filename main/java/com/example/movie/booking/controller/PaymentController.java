package com.example.movie.booking.controller;

import com.example.movie.booking.dto.PaymentRequest;
import com.example.movie.booking.entity.Payment;
import com.example.movie.booking.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Payment makePayment(@RequestBody PaymentRequest request){
        return paymentService.createPayment(request.getAmount());
    }
}
