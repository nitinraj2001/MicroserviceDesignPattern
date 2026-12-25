package com.nitin.orderbooking.monolithic.service.impl;

import com.nitin.orderbooking.monolithic.dto.NotificationRequest;
import com.nitin.orderbooking.monolithic.dto.NotificationResponse;
import com.nitin.orderbooking.monolithic.dto.PaymentRequest;
import com.nitin.orderbooking.monolithic.dto.PaymentResponse;
import com.nitin.orderbooking.monolithic.entity.*;
import com.nitin.orderbooking.monolithic.exception.OrderNotFoundException;
import com.nitin.orderbooking.monolithic.repository.OrderRepository;
import com.nitin.orderbooking.monolithic.repository.PaymentRepository;
import com.nitin.orderbooking.monolithic.service.PaymentService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final RestClient restClient;

    PaymentServiceImpl(PaymentRepository paymentRepository, OrderRepository orderRepository, RestClient restClient){
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
        this.restClient = restClient;
    }

    @Override
    public PaymentResponse initiatePayment(PaymentRequest paymentRequest) {
        // Initially set the payment status to INITIATED
        Payment payment = new Payment();
        // Now find the order for which payment is received, if order is not found then throw exception
        Order order = orderRepository.findById(paymentRequest.getOrderId())
                .orElseThrow(() -> new OrderNotFoundException("Order not found with ID: " + paymentRequest.getOrderId() + " payment can't be initiated"));
        // Now before initiating the payment we need to check whether the order is already paid or not, if order is already paid then throw exception
        boolean isPaymentExist = paymentRepository.existsByOrder_OrderId(paymentRequest.getOrderId());
        if (isPaymentExist) {
            // then check whether it is successfully or failed, if success then no need to initiate the payment again
            Optional<Payment> existingPayment = paymentRepository.findByOrder_OrderId(paymentRequest.getOrderId());
            if(existingPayment.isPresent() && existingPayment.get().getPaymentStatus() == PaymentStatus.SUCCESS) {
                throw new RuntimeException("Payment already received for order with ID: "
                        + paymentRequest.getOrderId() + " payment can't be initiated");
            }
            else if(existingPayment.isPresent() && existingPayment.get().getPaymentStatus() == PaymentStatus.FAILED) {
                payment = existingPayment.get();
            }
            if (existingPayment.isPresent() && existingPayment.get().getPaymentStatus() == PaymentStatus.INITIATED) {
                throw new IllegalStateException("Payment is already in progress");
            }
        }
        // If payment is failed then we can initiate the payment again
        payment.setPaymentStatus(PaymentStatus.INITIATED);
        // Now set the order for which payment is received
        payment.setOrder(order);
        // Now set the payment amount
        payment.setAmount(order.getAmount());
        // If payment is not done, then call the payment gateway to initiate the payment
        // For now we will just simulate the payment gateway call and set the payment status to SUCCESS
        payment.setPaymentStatus(PaymentStatus.SUCCESS);
        // Now save the payment to the database
        payment.setPaymentDate(java.time.LocalDateTime.now());
        payment.setTransactionReference("TXN" + System.currentTimeMillis());
        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);
        Payment currentPayment = paymentRepository.save(payment);
        // Need to send notification to user for successfully payment and order confirmation
        NotificationRequest notificationRequest = new NotificationRequest(currentPayment.getOrder().getOrderId(), currentPayment.getOrder().getUser().getId(),
                NotificationType.PAYMENT_SUCCESS, currentPayment.getTransactionReference());
        // Call the Notification service through rest client
        try{
            NotificationResponse notificationResponse = restClient.post().uri("/api/notifications")
                    .body(notificationRequest)
                    .retrieve()
                    .body(NotificationResponse.class);
        }catch(RestClientException rs){
            System.err.println(
                    "Payment successful, but notification delivery failed: " + rs.getMessage());
        }
        // Now return the payment response
        return new PaymentResponse(currentPayment.getPaymentId(), currentPayment.getOrder().getOrderId(),
                currentPayment.getOrder().getUser().getId(), currentPayment.getAmount(),
                currentPayment.getTransactionReference(),currentPayment.getPaymentDate(), currentPayment.getPaymentStatus());
    }
}
