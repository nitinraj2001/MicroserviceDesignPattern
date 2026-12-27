package com.nitin.order_booking.user_service.service;

import com.nitin.order_booking.user_service.dto.UserRequest;
import com.nitin.order_booking.user_service.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse saveUser(UserRequest userRequest);

    UserResponse getUserById(Long userId);

    List<UserResponse> getAllUsers();

    UserResponse deleteUser(Long userId);
}
