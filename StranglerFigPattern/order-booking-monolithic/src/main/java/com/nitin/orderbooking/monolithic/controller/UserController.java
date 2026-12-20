package com.nitin.orderbooking.monolithic.controller;

import com.nitin.orderbooking.monolithic.dto.UserRequest;
import com.nitin.orderbooking.monolithic.dto.UserResponse;
import com.nitin.orderbooking.monolithic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
