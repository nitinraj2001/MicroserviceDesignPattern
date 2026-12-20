package com.nitin.orderbooking.monolithic.service.impl;

import com.nitin.orderbooking.monolithic.dto.UserRequest;
import com.nitin.orderbooking.monolithic.dto.UserResponse;
import com.nitin.orderbooking.monolithic.entity.User;
import com.nitin.orderbooking.monolithic.repository.UserRepository;
import com.nitin.orderbooking.monolithic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserResponse saveUser(UserRequest userRequest) {
        // 1. Check if the user already exists by email
        if(userRepository.existsByEmail(userRequest.getEmail())){
            // 2. If user exists, then throw an exception
            throw new RuntimeException("User already exists with email: " + userRequest.getEmail());
        }
        // If user is not exist by email then we need to save the current user in our record
        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        User savedUser = userRepository.save(user);
        // Instead of returning the saved user entity, we will return a UserResponse DTO to the client
        // Why to return dto : To encapsulate the data and provide a clean API to the client
        UserResponse userResponse = new UserResponse();
        userResponse.setId(savedUser.getId());
        userResponse.setName(savedUser.getName());
        userResponse.setEmail(savedUser.getEmail());
        return userResponse;
    }
}
