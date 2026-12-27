package com.nitin.order_booking.order_service.service.impl;

import com.nitin.order_booking.order_service.dto.OrderRequest;
import com.nitin.order_booking.order_service.dto.OrderResponse;
import com.nitin.order_booking.order_service.dto.UserResponse;
import com.nitin.order_booking.order_service.entity.Order;
import com.nitin.order_booking.order_service.entity.OrderStatus;
import com.nitin.order_booking.order_service.event.OrderCreatedEvent;
import com.nitin.order_booking.order_service.event.OrderEventProducer;
import com.nitin.order_booking.order_service.exception.OrderNotFoundException;
import com.nitin.order_booking.order_service.repository.OrderRepository;
import com.nitin.order_booking.order_service.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private static final Logger log =
            LoggerFactory.getLogger(OrderServiceImpl.class);

    private final OrderRepository orderRepository;
    private final UserServiceClient userServiceClient;
    private final OrderEventProducer orderEventProducer;

    OrderServiceImpl(OrderRepository orderRepository, UserServiceClient userServiceClient, OrderEventProducer orderEventProducer){
        this.orderRepository = orderRepository;
        this.userServiceClient = userServiceClient;
        this.orderEventProducer = orderEventProducer;
    }

    @Override
    public OrderResponse createOrder(OrderRequest order) {
        log.info("Creating order for user ID: {}", order.getUserId());
        // Fetch the user details from the User Service using RestClient
        UserResponse userResponse = userServiceClient.getUserByUserId(order.getUserId());
        // check whether the user exist in our record or not, if not return 404
        if (userResponse == null) {
            log.error("User not found with ID: {}", order.getUserId());
            throw new OrderNotFoundException.UserNotFoundException("User not found with ID: " + order.getUserId() + " order can't be created");
        }
        // Firstly we need to set the status of the order to PENDING when the order is created
        Order newOrder = new Order();
        // Then set the order timestamp
        newOrder.setOrderDate(java.time.LocalDateTime.now());
        newOrder.setAmount(order.getAmount());
        newOrder.setUserId(order.getUserId());
        newOrder.setStatus(OrderStatus.PENDING);
        // Save the order to the database
        Order currentOrder = orderRepository.save(newOrder);
        log.info("Order created successfully with ID: {} for user ID: {}", currentOrder.getOrderId(), order.getUserId());
        // Now need to raise order-created event so that payment-service consume it and execute it's set of operations
        log.info("Raising order-created event for order ID: {} for user ID: {}", currentOrder.getOrderId(), order.getUserId());
        orderEventProducer.publishOrderCreatedEvent(new OrderCreatedEvent(currentOrder.getOrderId(), currentOrder.getOrderId(), currentOrder.getAmount()));

        return new OrderResponse(currentOrder.getOrderId(), currentOrder.getAmount(),
                currentOrder.getOrderDate(), currentOrder.getUserId(), currentOrder.getStatus());
    }

    @Override
    public List<OrderResponse> listAllOrdersByUser(Long userId) {
        log.info("Fetching all orders for user ID: {}", userId);
        // first check whether user exist corresponding to that user id
        UserResponse userResponse = userServiceClient.getUserByUserId(userId);
        // If user exist then we need to find all orders corresponding to that user id
        List<Order> orders = orderRepository.findByUserId(userId);
        log.info("Found {} orders for user ID: {}", orders.size(), userId);
        return orders.stream().map(order -> new OrderResponse(order.getOrderId(), order.getAmount(),
                order.getOrderDate(), userResponse.getId(), order.getStatus())).collect(java.util.stream.Collectors.toList());
    }
    @Override
    public OrderResponse getOrderByOrderId(Long orderId) {
        log.info("Fetching order details for order ID: {}", orderId);
        // first check whether order exist corresponding to that order id
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with ID: " + orderId));
        UserResponse userResponse = userServiceClient.getUserByUserId(order.getUserId());
        log.info("Order details fetched successfully for order ID: {}", orderId);
        return new OrderResponse(order.getOrderId(), order.getAmount(),
                order.getOrderDate(), userResponse.getId(), order.getStatus());
    }
}
