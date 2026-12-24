package com.nitin.orderbooking.monolithic.service;

import com.nitin.orderbooking.monolithic.dto.PaymentRequest;
import com.nitin.orderbooking.monolithic.dto.PaymentResponse;

public interface PaymentService {
    PaymentResponse initiatePayment(PaymentRequest paymentRequest);
}
