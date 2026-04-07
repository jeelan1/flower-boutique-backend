package com.flowershop.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(name = "spring.mail.host")
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${admin.email:admin@flowersonline.com}")
    private String adminEmail;

    public void sendOrderConfirmation(String toEmail, Long orderId, double total) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(toEmail);
            msg.setSubject("Order Confirmation - Flowers Online #" + orderId);
            msg.setText("Dear Customer,\n\nYour order #" + orderId + " has been placed!\nTotal: ₹" + total + "\n\nThank you!\nFlowers Online Team");
            mailSender.send(msg);
        } catch (Exception e) {
            System.out.println("Email failed: " + e.getMessage());
        }
    }

    public void sendFeedbackNotification(String reviewerEmail, int rating, String review) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(adminEmail);
            msg.setSubject("New Feedback - Rating: " + rating + "/5");
            msg.setText("From: " + reviewerEmail + "\nRating: " + rating + "/5\nReview: " + review);
            mailSender.send(msg);
        } catch (Exception e) {
            System.out.println("Feedback email failed: " + e.getMessage());
        }
    }

    public void sendContactNotification(String name, String email, String message) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(adminEmail);
            msg.setSubject("New Contact Message from " + name);
            msg.setText("From: " + name + " <" + email + ">\n\n" + message);
            mailSender.send(msg);
        } catch (Exception e) {
            System.out.println("Contact email failed: " + e.getMessage());
        }
    }
}
