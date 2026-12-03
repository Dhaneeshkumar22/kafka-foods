package com.example.kafka.controller;

import com.example.kafka.dto.OrderEvent;
import com.example.kafka.service.OrderProducerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderProducerService producerService;

    public OrderController(OrderProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public String placeOrder(@RequestBody OrderEvent order) {
        order.setOrderId(UUID.randomUUID().toString());
        order.setStatus("CREATED");
        producerService.sendOrder(order);
        return "Order placed: " + order.getOrderId();
    }
}