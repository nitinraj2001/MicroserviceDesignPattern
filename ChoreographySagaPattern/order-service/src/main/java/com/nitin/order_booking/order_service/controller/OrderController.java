package com.nitin.order_booking.order_service.controller;

import com.nitin.order_booking.order_service.dto.OrderRequest;
import com.nitin.order_booking.order_service.dto.OrderResponse;
import com.nitin.order_booking.order_service.dto.UserResponse;
import com.nitin.order_booking.order_service.service.OrderService;
import com.nitin.order_booking.order_service.service.impl.UserServiceClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserServiceClient userServiceClient;

    OrderController(OrderService orderService, UserServiceClient userServiceClient) {
        this.orderService = orderService;
        this.userServiceClient = userServiceClient;
    }

    @PostMapping("/")
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest orderRequest) {
        // Implementation for creating an order
        OrderResponse orderResponse = orderService.createOrder(orderRequest);
        UserResponse userResponse = userServiceClient.getUserByUserId(orderRequest.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED).body("Order placed by " + userResponse.getName() +
                " created successfully with ID: " + orderResponse.getOrderId()
                + " waiting for payment confirmation");
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable String orderId) {
        OrderResponse orderResponse = null;
        try{
            orderResponse = orderService.getOrderByOrderId(Long.parseLong(orderId));
        }catch (NumberFormatException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        return ResponseEntity.ok(orderResponse);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponse>> listAllOrdersByUser(@PathVariable String userId){
        List<OrderResponse> orders = orderService.listAllOrdersByUser(Long.parseLong(userId));
        return ResponseEntity.ok(orders);
    }
}
