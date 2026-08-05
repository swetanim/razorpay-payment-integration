package com.example.razorpaypaymentdemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendPaymentSuccessEmail(String toEmail,
                                        String customerName,
                                        String paymentId,
                                        String orderId,
                                        double amount) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("swetanim3@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Payment Successful");

        String emailBody =
                "Dear " + customerName + ",\n\n" +
                        "Your payment has been successfully processed.\n\n" +
                        "Payment ID : " + paymentId + "\n" +
                        "Order ID : " + orderId + "\n" +
                        "Amount : ₹" + amount + "\n\n" +
                        "Thank you!";

        message.setText(emailBody);

        try {
            System.out.println("========== EMAIL SERVICE STARTED ==========");
            System.out.println("Sending email to: " + toEmail);

            mailSender.send(message);

            System.out.println("Email sent successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

