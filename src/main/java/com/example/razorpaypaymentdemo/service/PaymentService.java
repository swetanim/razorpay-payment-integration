package com.example.razorpaypaymentdemo.service;

import com.example.razorpaypaymentdemo.dto.OrderEvent;
import com.example.razorpaypaymentdemo.dto.PaymentVerificationRequest;
import com.example.razorpaypaymentdemo.model.PaymentEvent;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger logger =
            LoggerFactory.getLogger(PaymentService.class);

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    private final KafkaProducerService kafkaProducerService;

    public PaymentService(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    public Order createOrder() throws Exception {

        try {

            logger.info("Creating Razorpay client");

            RazorpayClient razorpay = new RazorpayClient(keyId, keySecret);

            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", 1000);
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", "txn_1001");

            logger.info("Creating Razorpay order...");

            Order order = razorpay.orders.create(orderRequest);

            String orderId = order.get("id").toString();

            logger.info("Order created successfully. Order ID: {}", orderId);

            // Create Order Event
            OrderEvent orderEvent = new OrderEvent(
                    orderId,
                    Integer.parseInt(order.get("amount").toString()),
                    order.get("currency").toString(),
                    order.get("receipt").toString(),
                    order.get("status").toString()
            );

            // Publish Order Event
            kafkaProducerService.sendOrderEvent(orderEvent);

            logger.info("Order event published to Kafka");

            return order;

        } catch (Exception e) {

            logger.error("Failed to create Razorpay order", e);
            throw e;
        }
    }

    public String verifyPayment(PaymentVerificationRequest request) {

        logger.info("=================================");
        logger.info("Verify Payment API Called");
        logger.info("=================================");

        PaymentEvent paymentEvent = new PaymentEvent(
                request.getRazorpay_payment_id(),
                request.getRazorpay_order_id(),
                "SUCCESS",
                request.getCustomerEmail(),
                request.getCustomerName(),
                request.getAmount()
        );

        kafkaProducerService.sendPaymentEvent(paymentEvent);

        logger.info("Payment Event Published Successfully");

        return "Payment Verified Successfully";
    }
}