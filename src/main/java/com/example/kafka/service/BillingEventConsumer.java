package com.example.kafka.service;

import com.example.kafka.config.KafkaProducerConfig;
import com.example.kafka.dto.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Second consumer on the same "order-events" topic.
 * It uses its own consumer group ("billing-group"), so Kafka delivers
 * every order to it independently of "order-processing-group".
 */
@Slf4j
@Service
public class BillingEventConsumer {

    @KafkaListener(
            topics = KafkaProducerConfig.ORDER_TOPIC,
            groupId = "billing-group"
    )
    public void logBill(OrderEvent order) {
        log.info("BILL | orderId={} | customerName={}",
                order.getOrderId(),
                order.getCustomerName());
    }
}