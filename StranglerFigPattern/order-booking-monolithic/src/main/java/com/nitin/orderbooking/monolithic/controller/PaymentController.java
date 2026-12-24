package com.nitin.orderbooking.monolithic.controller;

import com.nitin.orderbooking.monolithic.dto.PaymentRequest;
import com.nitin.orderbooking.monolithic.dto.PaymentResponse;
import com.nitin.orderbooking.monolithic.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/")
    public ResponseEntity<PaymentResponse> initiatePayment(@RequestBody PaymentRequest paymentRequest) {
        // Call the payment service to initiate the payment
        PaymentResponse paymentResponse = paymentService.initiatePayment(paymentRequest);
        return ResponseEntity.ok(paymentResponse);
    }
}
