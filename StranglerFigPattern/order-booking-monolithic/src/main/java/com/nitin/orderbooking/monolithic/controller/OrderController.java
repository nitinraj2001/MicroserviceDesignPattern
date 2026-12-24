package com.nitin.orderbooking.monolithic.controller;

import com.nitin.orderbooking.monolithic.dto.OrderRequest;
import com.nitin.orderbooking.monolithic.dto.OrderResponse;
import com.nitin.orderbooking.monolithic.dto.UserResponse;
import com.nitin.orderbooking.monolithic.service.OrderService;
import com.nitin.orderbooking.monolithic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest orderRequest) {
        // Implementation for creating an order
        OrderResponse orderResponse = orderService.createOrder(orderRequest);
        UserResponse user = userService.getUserById(orderResponse.getUserId());

        return ResponseEntity.status(HttpStatus.CREATED).body("Order placed by " + user.getName() +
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
