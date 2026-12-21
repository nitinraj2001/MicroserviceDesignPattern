package com.nitin.orderbooking.monolithic.dto;

import com.nitin.orderbooking.monolithic.entity.OrderStatus;
import com.nitin.orderbooking.monolithic.entity.User;

import java.time.LocalDateTime;

public class OrderResponse {
    private Long orderId;
    private double totalAmount;
    private LocalDateTime orderDate;
    private User user;
    private OrderStatus status;

    public OrderResponse(Long orderId, double totalAmount, LocalDateTime orderDate, User user, OrderStatus orderStatus) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
        this.user = user;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setStatus(OrderStatus orderStatus) {
        this.status = orderStatus;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
