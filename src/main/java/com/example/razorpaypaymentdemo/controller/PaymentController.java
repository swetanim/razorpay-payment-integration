package com.example.razorpaypaymentdemo.controller;

import com.example.razorpaypaymentdemo.dto.PaymentVerificationRequest;
import com.example.razorpaypaymentdemo.service.PaymentService;
import com.razorpay.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/test")
    public String test() {
        return "Application is working!";
    }

    @GetMapping("/create-order")
    public String createOrder() throws Exception {

        Order order = paymentService.createOrder();
        return order.toString();
    }

    @PostMapping("/verify-payment")
    public String verifyPayment(@RequestBody PaymentVerificationRequest request) {

        System.out.println("=================================");
        System.out.println("Verify Payment API Called");
        System.out.println("=================================");

        return paymentService.verifyPayment(request);
    }
}
