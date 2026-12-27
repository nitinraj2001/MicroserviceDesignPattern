package com.nitin.order_booking.order_service.service;

import com.nitin.order_booking.order_service.dto.OrderRequest;
import com.nitin.order_booking.order_service.dto.OrderResponse;
import com.nitin.order_booking.order_service.dto.UserResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest order);
    List<OrderResponse> listAllOrdersByUser(Long userId);
    OrderResponse getOrderByOrderId(Long orderId);


}
