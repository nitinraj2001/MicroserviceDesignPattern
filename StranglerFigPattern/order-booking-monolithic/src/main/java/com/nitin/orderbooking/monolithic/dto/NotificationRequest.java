package com.nitin.orderbooking.monolithic.dto;

import com.nitin.orderbooking.monolithic.entity.NotificationType;

public class NotificationRequest {
    private Long userId;
    private Long orderId;
    private NotificationType notificationType;
    private String transactionReference;

    public NotificationRequest(Long orderId, Long id, NotificationType notificationType, String transactionReference) {
        this.userId = id;
        this.orderId = orderId;
        this.notificationType = notificationType;
        this.transactionReference = transactionReference;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public NotificationType getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(NotificationType notificationType) {
        this.notificationType = notificationType;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }
}
