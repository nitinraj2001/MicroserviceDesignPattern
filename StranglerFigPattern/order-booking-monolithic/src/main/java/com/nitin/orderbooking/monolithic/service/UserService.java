package com.nitin.orderbooking.monolithic.service;

import com.nitin.orderbooking.monolithic.dto.UserRequest;
import com.nitin.orderbooking.monolithic.dto.UserResponse;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {

    UserResponse saveUser(UserRequest userRequest);

    UserResponse getUserById(Long userId);

    List<UserResponse> getAllUsers();

    UserResponse deleteUser(Long userId);
}
