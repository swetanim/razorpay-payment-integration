package com.example.razorpaypaymentdemo.model;

public class PaymentEvent {

    private String paymentId;
    private String orderId;
    private String status;
    private String email;
    private String customerName;
    private double amount;

    // Default Constructor
    public PaymentEvent() {
    }

    // Parameterized Constructor
    public PaymentEvent(String paymentId,
                        String orderId,
                        String status,
                        String email,
                        String customerName,
                        double amount) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.status = status;
        this.email = email;
        this.customerName = customerName;
        this.amount = amount;
    }

    // Getter and Setter for paymentId
    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    // Getter and Setter for orderId
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    // Getter and Setter for status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Getter and Setter for email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter and Setter for customerName
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // Getter and Setter for amount
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
