package com.nitin.orderbooking.monolithic.dto;

import com.nitin.orderbooking.monolithic.entity.OrderStatus;
import com.nitin.orderbooking.monolithic.entity.User;

import java.time.LocalDateTime;

public class OrderResponse {
    private Long orderId;
    private double totalAmount;
    private LocalDateTime orderDate;
    private Long userId;
    private OrderStatus status;

    public OrderResponse(Long orderId, double totalAmount, LocalDateTime orderDate, Long userId, OrderStatus orderStatus) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
        this.userId = userId;
        this.status = orderStatus;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setStatus(OrderStatus orderStatus) {
        this.status = orderStatus;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
