package com.nitin.orderbooking.monolithic.service;

import com.nitin.orderbooking.monolithic.dto.UserRequest;
import com.nitin.orderbooking.monolithic.dto.UserResponse;
import org.springframework.stereotype.Service;

public interface UserService {

    UserResponse saveUser(UserRequest userRequest);
}
