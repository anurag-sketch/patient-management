package com.example.notification_service.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    // Inject JavaMailSender to handle email sending
    private final JavaMailSender mailSender;
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // Method to send a welcome email
    public void sendWelcomeEmail(String to, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("anuragsharmaasas1@gmail.com");
        message.setTo(to);
        message.setSubject("Welcome to Our Service");
        message.setText("Dear " + name + ",\n\nThank you for registering with us!\n\nBest regards,\nThe Team");
        mailSender.send(message);
    }

}
