package com.example.razorpaypaymentdemo.service;

import com.example.razorpaypaymentdemo.dto.OrderEvent;
import com.example.razorpaypaymentdemo.model.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final String ORDER_TOPIC = "order-created";
    private static final String PAYMENT_TOPIC = "payment-success";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrderEvent(OrderEvent orderEvent) {

        kafkaTemplate.send(ORDER_TOPIC, orderEvent);

        System.out.println("Order Event Published Successfully");
    }

    public void sendPaymentEvent(PaymentEvent paymentEvent) {

        kafkaTemplate.send(PAYMENT_TOPIC, paymentEvent);

        System.out.println("Payment Event Published Successfully");
    }
}