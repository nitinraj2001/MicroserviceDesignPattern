package com.nitin.orderbooking.monolithic.service.impl;

import com.nitin.orderbooking.monolithic.dto.OrderRequest;
import com.nitin.orderbooking.monolithic.dto.OrderResponse;
import com.nitin.orderbooking.monolithic.entity.Order;
import com.nitin.orderbooking.monolithic.entity.OrderStatus;
import com.nitin.orderbooking.monolithic.entity.User;
import com.nitin.orderbooking.monolithic.exception.OrderNotFoundException;
import com.nitin.orderbooking.monolithic.exception.UserNotFoundException;
import com.nitin.orderbooking.monolithic.repository.OrderRepository;
import com.nitin.orderbooking.monolithic.repository.UserRepository;
import com.nitin.orderbooking.monolithic.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public OrderResponse createOrder(OrderRequest order) {
        // check whether the user exist in our record or not, if not return 404
        User user = userRepository.findById(order.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: "
                        + order.getUserId() + "order can't be created"));
        // Firstly we need to set the status of the order to PENDING when the order is created
        Order newOrder = new Order();
        // Then set the order timestamp
        newOrder.setOrderDate(java.time.LocalDateTime.now());
        // update the user corresponding to the order
        newOrder.setUser(user);
        newOrder.setAmount(order.getAmount());
        newOrder.setStatus(OrderStatus.PENDING);
        // Save the order to the database
        Order currentOrder = orderRepository.save(newOrder);
        return new OrderResponse(currentOrder.getOrderId(), currentOrder.getAmount(),
                currentOrder.getOrderDate(), currentOrder.getUser().getId(), currentOrder.getStatus());
    }

    @Override
    public List<OrderResponse> listAllOrdersByUser(Long userId) {
        // first check whether user exist corresponding to that user id
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));
        // If user exist then we need to find all orders corresponding to that user id
        List<Order> orders = orderRepository.findOrdersWithUserByUserId(userId);
        return orders.stream().map(order -> new OrderResponse(order.getOrderId(), order.getAmount(),
                order.getOrderDate(), order.getUser().getId(), order.getStatus())).collect(java.util.stream.Collectors.toList());
    }
    @Override
    public OrderResponse getOrderByOrderId(Long orderId) {
        // first check whether order exist corresponding to that order id
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with ID: " + orderId));
        return new OrderResponse(order.getOrderId(), order.getAmount(),
                order.getOrderDate(), order.getUser().getId(), order.getStatus());
    }
}
