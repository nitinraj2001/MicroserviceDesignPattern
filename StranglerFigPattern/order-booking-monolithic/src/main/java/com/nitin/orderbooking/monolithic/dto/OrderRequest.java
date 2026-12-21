package com.nitin.orderbooking.monolithic.dto;

import com.nitin.orderbooking.monolithic.entity.OrderStatus;
import com.nitin.orderbooking.monolithic.entity.User;

import java.time.LocalDateTime;

public class OrderRequest {
    private double amount;
    private LocalDateTime orderDate;
    private User user;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
}
