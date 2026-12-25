package com.nitin.orderbooking.monolithic.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig{
    // You can define beans for RestTemplate or WebClient here if needed
    @Bean
    public RestClient restClient() {
        return RestClient.create("http://localhost:8081"); // Base URL for the Notification Service
    }
}
