package com.nitin.order_booking.user_service.controller;

import com.nitin.order_booking.user_service.dto.UserRequest;
import com.nitin.order_booking.user_service.dto.UserResponse;
import com.nitin.order_booking.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseEntity<String> saveUser(@RequestBody UserRequest userRequest) {
        UserResponse userResponse = userService.saveUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body("User with email:: " + userResponse.getEmail() +
                " is created successfully with id:: " + userResponse.getId());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserDetails(@PathVariable Long id){
        // 1. Firstly check if user exist in our record if yes return it
        UserResponse userResponse = userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(userResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        UserResponse deletedUser = userService.deleteUser(id);
        return ResponseEntity.ok("User with id " + deletedUser.getId() +
                " has been deleted successfully.");
    }
}
