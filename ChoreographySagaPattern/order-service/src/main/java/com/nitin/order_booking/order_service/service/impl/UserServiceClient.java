package com.nitin.order_booking.order_service.service.impl;

import com.nitin.order_booking.order_service.dto.UserResponse;
import com.nitin.order_booking.order_service.exception.OrderNotFoundException;
import com.nitin.order_booking.order_service.exception.UserServiceUnavailableException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceClient {

    private final RestClient restClient;

    @CircuitBreaker(name = "userService", fallbackMethod = "userServiceFallback")
    @Retry(name = "userService")
    public UserResponse getUserByUserId(Long userId)
            throws OrderNotFoundException.UserNotFoundException {

        log.info("Fetching user details for userId: {}", userId);

        try {
            UserResponse userResponse = restClient.get()
                    .uri("/api/users/{userId}", userId)
                    .retrieve()
                    .body(UserResponse.class);

            if (userResponse == null) {
                throw new OrderNotFoundException.UserNotFoundException(
                        "User not found with ID: " + userId);
            }

            log.info("Successfully fetched user details for userId: {}", userId);

            return userResponse;

        }
        catch (HttpClientErrorException.NotFound e) {
           log.warn("User not found with ID: {}", userId);

           throw new OrderNotFoundException.UserNotFoundException(
                "User not found with ID: " + userId);
        }
        catch (ResourceAccessException e) {
            log.error("Unable to communicate with User Service for userId: {}",
                    userId, e);

            throw new UserServiceUnavailableException(
                    "User Service is unavailable. Please try again later.", e);
        }
    }

    private UserResponse userServiceFallback(
            Long userId, Throwable throwable) {

        log.error(
                "User Service fallback triggered for userId: {}. Reason: {}",
                userId,
                throwable.getMessage()
        );

        if (throwable instanceof OrderNotFoundException.UserNotFoundException ex) {
            throw ex;
        }

        throw new UserServiceUnavailableException(
                "User Service is temporarily unavailable. Please try again later.",
                throwable
        );
    }
}
