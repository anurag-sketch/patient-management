package com.example.notification_service.controller;

import com.example.notification_service.service.EmailService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmailController {

    private final EmailService emailService;
    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

//    @GetMapping("/test-mail")
//    public String testMail() {
//        // For testing purposes, sending email to a fixed address
//        emailService.sendWelcomeEmail("anuragsharmaasas0@gmail.com", "Anurag Sharma");
//        return "Email sent successfully!";
//    }
}
