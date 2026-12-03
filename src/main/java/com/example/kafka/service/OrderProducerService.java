package com.example.kafka.service;

import com.example.kafka.config.KafkaProducerConfig;
import com.example.kafka.dto.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderProducerService {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public OrderProducerService(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(OrderEvent order) {
        kafkaTemplate.send(KafkaProducerConfig.ORDER_TOPIC, order.getOrderId(), order)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("Order sent: {} | Partition: {} | Offset: {}",
                                order.getOrderId(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    } else {
                        log.error("Failed to send order: {}", order.getOrderId(), ex);
                    }
                });
    }
}