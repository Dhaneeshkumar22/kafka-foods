package com.example.kafka.service;

import com.example.kafka.config.KafkaProducerConfig;
import com.example.kafka.dto.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class InvoiceEventConsumer {

    @KafkaListener(
            topics = KafkaProducerConfig.ORDER_TOPIC,
            groupId = "invoice-group"
    )
    public void createInvoice(OrderEvent order) {
        log.info("INVOICE | orderId={} | amount={}",
                order.getOrderId(), order.getAmount());
    }
}