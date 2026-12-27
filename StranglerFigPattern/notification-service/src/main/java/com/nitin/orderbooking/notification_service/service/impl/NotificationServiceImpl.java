package com.nitin.orderbooking.notification_service.service.impl;

import com.nitin.orderbooking.notification_service.dto.NotificationRequest;
import com.nitin.orderbooking.notification_service.dto.NotificationResponse;
import com.nitin.orderbooking.notification_service.entity.Notification;
import com.nitin.orderbooking.notification_service.entity.NotificationType;
import com.nitin.orderbooking.notification_service.repository.NotificationRepository;
import com.nitin.orderbooking.notification_service.service.NotificationService;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    NotificationServiceImpl(NotificationRepository notificationRepository){
        this.notificationRepository = notificationRepository;
    }
    @Transactional
    @Override
    public NotificationResponse createNotification(NotificationRequest notificationRequest) {
        System.out.println("Current thread name-> " + Thread.currentThread().getName());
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
        notification.setRead(false);
        notification.setSendTime(LocalDateTime.now());
        notificationRepository.save(notification);
        return new NotificationResponse(notification.getId(), notification.getMessage(),
                notification.getOrderId(), notification.getUserId());
    }

    @Override
    public List<NotificationResponse> getNotificationsByUser(Long userId) {
        return notificationRepository.findByUserIdOrderBySendTimeDesc(userId).stream()
                .map(notification -> new NotificationResponse(notification.getId(), notification.getMessage(),
                        notification.getOrderId(), notification.getUserId()))
                .toList();
    }
}
