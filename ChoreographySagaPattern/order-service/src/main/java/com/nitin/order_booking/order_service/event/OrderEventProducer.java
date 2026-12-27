package com.nitin.order_booking.order_service.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducer {

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    private static final String TOPIC = "order-created";

    public void publishOrderCreatedEvent(OrderCreatedEvent event) {

        log.info("Publishing OrderCreated event for orderId: {}",
                event.getOrderId());

        kafkaTemplate.send(TOPIC, event.getOrderId().toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish OrderCreated event for orderId: {}",
                                event.getOrderId(), ex);
                    } else {
                        log.info("OrderCreated event published successfully. orderId: {}, partition: {}",
                                event.getOrderId(),
                                result.getRecordMetadata().partition());
                    }
                });
    }
}
