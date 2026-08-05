package com.example.razorpaypaymentdemo.service;

import com.example.razorpaypaymentdemo.dto.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumerService {

    @KafkaListener(topics = "order-created", groupId = "order-group")
    public void consume(OrderEvent event) {

        System.out.println("=================================");
        System.out.println("Order Event Received from Kafka");
        System.out.println("Order ID : " + event.getOrderId());
        System.out.println("Amount   : " + event.getAmount());
        System.out.println("Currency : " + event.getCurrency());
        System.out.println("Receipt  : " + event.getReceipt());
        System.out.println("Status   : " + event.getStatus());
        System.out.println("=================================");
    }
}