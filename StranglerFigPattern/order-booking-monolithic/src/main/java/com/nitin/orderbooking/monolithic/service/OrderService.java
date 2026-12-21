package com.nitin.orderbooking.monolithic.service;

import com.nitin.orderbooking.monolithic.dto.OrderRequest;
import com.nitin.orderbooking.monolithic.dto.OrderResponse;

public interface OrderService {
    public OrderResponse createOrder(OrderRequest order);
}
