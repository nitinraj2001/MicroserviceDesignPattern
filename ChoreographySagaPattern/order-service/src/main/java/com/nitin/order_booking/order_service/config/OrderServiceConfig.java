package com.nitin.order_booking.order_service.config;

import com.nitin.order_booking.order_service.event.OrderCreatedEvent;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryRegistry;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class OrderServiceConfig {

    private static final Logger log =
            LoggerFactory.getLogger(OrderServiceConfig.class);

    // Rest Client bean for communicating with the User Service,
    // It is synchronous communication, which is not ideal for microservices.
    // Consider using asynchronous messaging or event-driven architecture for better decoupling.
    @Bean
    RestClient restClient() {
        // Configure the HttpClient with a timeout to avoid hanging requests
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(2)).build();
        // Set a timeout for the RestClient to avoid hanging requests
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory(httpClient);
        factory.setReadTimeout(Duration.ofSeconds(2));
        return RestClient.builder().baseUrl("http://localhost:8083")
                .requestFactory(factory).build();
    }


    @Bean
    public ApplicationRunner retryEventLogger(
            RetryRegistry retryRegistry) {

        return args -> {

            Retry retry = retryRegistry.retry("userService");

            retry.getEventPublisher()
                    .onRetry(event ->
                            log.warn("Retry attempt: {}, Name: {}, Last exception: {}",
                                    event.getNumberOfRetryAttempts(),
                                    event.getName(),
                                    event.getLastThrowable().getMessage()))
                    .onSuccess(event ->
                            log.info("Retry operation successful: {}", event.getName()))
                    .onError(event ->
                            log.error("Retry operation failed after all attempts: {}",
                                    event.getName()));
        };
    }

    @Bean
    public ProducerFactory<String, OrderCreatedEvent> producerFactory() {

        Map<String, Object> config = new HashMap<>();

        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        return new DefaultKafkaProducerFactory<>(config);
    }

    @Bean
    public KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}
