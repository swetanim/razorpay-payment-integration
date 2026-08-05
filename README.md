# Razorpay Payment Gateway Integration with Apache Kafka

## Project Overview

This project demonstrates an event-driven payment processing system using **Spring Boot**, **Razorpay Payment Gateway**, **Apache Kafka**, and **JavaMailSender**.

The application creates Razorpay orders, verifies payment requests, publishes payment events to Kafka, consumes the events, and sends payment confirmation emails.

---

## Technologies Used

- Java 17
- Spring Boot 3.x
- Maven
- Razorpay Java SDK
- Apache Kafka 3.9
- Apache ZooKeeper
- Spring Kafka
- Spring Mail (JavaMailSender)
- Gmail SMTP
- HTML, JavaScript
- IntelliJ IDEA
- Git & GitHub

---

## Project Architecture

```
Customer
    │
    ▼
Frontend (HTML + JavaScript)
    │
    ▼
PaymentController
    │
    ▼
PaymentService
    │
    ▼
Kafka Producer
    │
    ▼
Kafka Topic (payment-success)
    │
    ▼
Kafka Consumer
    │
    ▼
EmailService
    │
    ▼
Customer receives Payment Confirmation Email
```

---

## Project Structure

```
src
 └── main
      ├── controller
      │      PaymentController
      │
      ├── service
      │      PaymentService
      │      KafkaProducerService
      │      KafkaConsumerService
      │      EmailService
      │
      ├── dto
      │      PaymentVerificationRequest
      │
      ├── model
      │      PaymentEvent
      │
      └── resources
             application.properties
```

---

## Features

- Create Razorpay Order
- Verify Payment Request
- Event-driven architecture using Kafka
- Payment Event Producer
- Payment Event Consumer
- Automatic Email Notification
- REST APIs
- JSON Communication
- Exception Handling
- Spring Dependency Injection

---

## REST APIs

### Test API

```
GET /api/payment/test
```

Returns:

```
Application is working!
```

---

### Create Razorpay Order

```
GET /api/payment/create-order
```

Creates a Razorpay order.

---

### Verify Payment

```
POST /api/payment/verify-payment
```

Sample Request

```json
{
  "razorpay_payment_id": "pay_xxxxxxxxx",
  "razorpay_order_id": "order_xxxxxxxxx",
  "customerName": "Sweta",
  "customerEmail": "example@gmail.com",
  "amount": 10.0
}
```

---

## Kafka Topic

```
payment-success
```

Producer publishes:

```
PaymentEvent
```

Consumer listens and triggers:

```
EmailService
```

---

## PaymentEvent Model

Contains

- Payment ID
- Order ID
- Status
- Customer Name
- Customer Email
- Amount

---

## Email Notification

After successful payment:

- Customer Name
- Payment ID
- Order ID
- Amount

are included in the confirmation email.

---

## Kafka Configuration

```
spring.kafka.bootstrap-servers=localhost:9092
```

Producer

- JsonSerializer

Consumer

- JsonDeserializer

Consumer Group

```
payment-group
```

---

## Project Flow

```
Customer Clicks Pay

        │

        ▼

Create Razorpay Order

        │

        ▼

Complete Payment

        │

        ▼

Verify Payment API

        │

        ▼

Publish PaymentEvent to Kafka

        │

        ▼

Kafka Consumer Receives Event

        │

        ▼

Email Notification Sent
```

---

## Prerequisites

- Java 17
- Maven
- Apache Kafka 3.9
- Apache ZooKeeper
- Razorpay Test Account
- Gmail App Password

---

## Running the Project

### 1. Clone Repository

```
git clone <repository-url>
```

---

### 2. Configure application.properties

Add:

- Razorpay Key ID
- Razorpay Secret
- Gmail Username
- Gmail App Password
- Kafka Bootstrap Server

---

### 3. Start ZooKeeper

```
zookeeper-server-start.bat config\zookeeper.properties
```

---

### 4. Start Kafka Broker

```
kafka-server-start.bat config\server.properties
```

---

### 5. Run Spring Boot Application

Run:

```
RazorpayPaymentDemoApplication
```

---

### 6. Open Browser

```
http://localhost:8080
```

---

### 7. Complete Payment

After successful payment:

✔ Payment Verified

✔ Kafka Event Published

✔ Kafka Consumer Receives Event

✔ Email Notification Sent

---

## Future Enhancements

- Razorpay Signature Verification
- Kafka Retry Mechanism
- Dead Letter Queue (DLQ)
- Payment History
- Database Integration
- Docker Support
- Kubernetes Deployment
- CI/CD Pipeline
- Monitoring using Prometheus & Grafana

---

## Author

**Sweta Kumari**

Senior Software Engineer

Java | Spring Boot | Kafka | REST APIs | SQL | Razorpay Integration

---