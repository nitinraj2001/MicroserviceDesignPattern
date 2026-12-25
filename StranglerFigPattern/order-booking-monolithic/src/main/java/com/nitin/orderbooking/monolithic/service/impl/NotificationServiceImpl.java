package com.nitin.orderbooking.monolithic.service.impl;

import com.nitin.orderbooking.monolithic.dto.NotificationRequest;
import com.nitin.orderbooking.monolithic.dto.NotificationResponse;
import com.nitin.orderbooking.monolithic.entity.Notification;
import com.nitin.orderbooking.monolithic.entity.NotificationType;
import com.nitin.orderbooking.monolithic.repository.NotificationRepository;
import com.nitin.orderbooking.monolithic.service.NotificationService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    NotificationServiceImpl(NotificationRepository notificationRepository){
        this.notificationRepository = notificationRepository;
    }
    @Override
    public NotificationResponse createNotification(NotificationRequest notificationRequest) {
        Notification notification = new Notification();
        notification.setOrderId(notificationRequest.getOrderId());
        notification.setUserId(notificationRequest.getUserId());
        String notificationMessage;
        notification.setNotificationType(notificationRequest.getNotificationType());
        if(notification.getNotificationType() == NotificationType.PAYMENT_SUCCESS){
            notificationMessage = "Payment successful for order ID: " + notificationRequest.getOrderId()
                    + ". Transaction reference: " + notificationRequest.getTransactionReference()
                    + "Order will be delivered by " + LocalDateTime.now().plusDays(1) +   ". Thank you for your purchase!";
        }
        else{
            notificationMessage = "Payment failed for order ID: " + notificationRequest.getOrderId() + ". Please try again.";
        }
        notification.setMessage(notificationMessage);
        notification.setSendTime(java.time.LocalDateTime.now());
        notificationRepository.save(notification);
        return new NotificationResponse(notification.getId(), notification.getMessage(),
                notification.getOrderId(), notification.getUserId());
    }
}
