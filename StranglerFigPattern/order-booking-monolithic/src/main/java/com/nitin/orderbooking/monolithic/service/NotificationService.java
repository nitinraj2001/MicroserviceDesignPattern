package com.nitin.orderbooking.monolithic.service;

import com.nitin.orderbooking.monolithic.dto.NotificationRequest;
import com.nitin.orderbooking.monolithic.dto.NotificationResponse;

public interface NotificationService {
    NotificationResponse createNotification(NotificationRequest notificationRequest);
}
