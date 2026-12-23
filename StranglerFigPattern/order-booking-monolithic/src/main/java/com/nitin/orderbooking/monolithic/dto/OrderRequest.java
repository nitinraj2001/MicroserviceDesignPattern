package com.nitin.orderbooking.monolithic.dto;

import com.nitin.orderbooking.monolithic.entity.OrderStatus;
import com.nitin.orderbooking.monolithic.entity.User;

import java.time.LocalDateTime;

public class OrderRequest {
    private double amount;
    private LocalDateTime orderDate;
    private Long userId;
    private OrderStatus orderStatus;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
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

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
}
