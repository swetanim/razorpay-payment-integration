package com.example.razorpaypaymentdemo.service;

import com.example.razorpaypaymentdemo.model.PaymentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final EmailService emailService;

    public KafkaConsumerService(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "payment-success", groupId = "payment-group")
    public void consume(PaymentEvent event) {

        System.out.println("=================================");
        System.out.println("Payment Event Received from Kafka");
        System.out.println("Payment ID : " + event.getPaymentId());
        System.out.println("Order ID   : " + event.getOrderId());
        System.out.println("Email      : " + event.getEmail());
        System.out.println("Customer   : " + event.getCustomerName());
        System.out.println("Amount     : " + event.getAmount());
        System.out.println("=================================");

        emailService.sendPaymentSuccessEmail(
                event.getEmail(),
                event.getCustomerName(),
                event.getPaymentId(),
                event.getOrderId(),
                event.getAmount()
        );
    }
}