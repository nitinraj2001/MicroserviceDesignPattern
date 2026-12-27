package com.nitin.orderbooking.notification_service.dto;

public class NotificationResponse {
    private Long notificationId;
    private String message;
    private Long orderId;
    private Long userId;

    public NotificationResponse(Long notificationId, String message, Long orderId, Long userId) {
        this.notificationId = notificationId;
        this.message = message;
        this.orderId = orderId;
        this.userId = userId;
    }

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
