package com.nitin.orderbooking.notification_service.service;

import com.nitin.orderbooking.notification_service.dto.NotificationRequest;
import com.nitin.orderbooking.notification_service.dto.NotificationResponse;

import java.util.List;

public interface NotificationService {
    NotificationResponse createNotification(NotificationRequest notificationRequest);

    List<NotificationResponse> getNotificationsByUser(Long userId);
}
