package com.nitin.orderbooking.monolithic.service.impl;

import com.nitin.orderbooking.monolithic.dto.OrderRequest;
import com.nitin.orderbooking.monolithic.dto.OrderResponse;
import com.nitin.orderbooking.monolithic.entity.Order;
import com.nitin.orderbooking.monolithic.entity.OrderStatus;
import com.nitin.orderbooking.monolithic.repository.OrderRepository;
import com.nitin.orderbooking.monolithic.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public OrderResponse createOrder(OrderRequest order) {
        // Firstly we need to set the status of the order to PENDING when the order is created
        Order newOrder = new Order();
        // Then set the order timestamp
        newOrder.setOrderDate(java.time.LocalDateTime.now());
        // Save the order to the database
        Order currentOrder = orderRepository.save(newOrder);
        return new OrderResponse(currentOrder.getOrderId(), currentOrder.getAmount(),
                currentOrder.getOrderDate(), currentOrder.getUser(), currentOrder.getStatus());
    }
}
