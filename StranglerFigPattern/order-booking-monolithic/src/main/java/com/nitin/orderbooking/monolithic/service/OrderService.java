package com.nitin.orderbooking.monolithic.service;

import com.nitin.orderbooking.monolithic.dto.OrderRequest;
import com.nitin.orderbooking.monolithic.dto.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest order);
    List<OrderResponse> listAllOrdersByUser(Long userId);
    OrderResponse getOrderByOrderId(Long orderId);


}
