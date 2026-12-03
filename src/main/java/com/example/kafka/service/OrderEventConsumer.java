
package com.example.kafka.service;

import com.example.kafka.config.KafkaProducerConfig;
import com.example.kafka.dto.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderEventConsumer {

    @KafkaListener(
            topics = KafkaProducerConfig.ORDER_TOPIC,
            groupId = "order-processing-group"
    )
    public void consumeOrder(OrderEvent order) {

        log.info("========== ORDER RECEIVED ==========");

        log.info("Order ID: {}", order.getOrderId());
        log.info("Customer: {}", order.getCustomerName());
        log.info("Item: {}", order.getItem());
        log.info("Quantity: {}", order.getQuantity());
        log.info("Amount: {}", order.getAmount());
        log.info("Status: {}", order.getStatus());

        log.info("====================================");
    }
}
