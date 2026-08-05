package com.example.razorpaypaymentdemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class WebhookController {

    @PostMapping("/webhook")
    public ResponseEntity<String> handleWebhook(
            @RequestBody String payload,
            @RequestHeader("X-Razorpay-Signature") String signature) {

        System.out.println("Webhook Received");
        System.out.println("Signature: " + signature);
        System.out.println("Payload: " + payload);

        // TODO: Verify signature
        // TODO: Update payment status in database

        return ResponseEntity.ok("Webhook Received Successfully");
    }
}