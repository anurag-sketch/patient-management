package com.example.notification_service.kafka;


import com.example.notification_service.service.EmailService;
import org.apache.kafka.shaded.com.google.protobuf.InvalidProtocolBufferException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private final EmailService emailService;
    public KafkaConsumer(EmailService emailService) {
        System.out.println("Anurag: Inside Constructor of Kafka Consumer class of notification service");
        this.emailService = emailService;
    }

    // Method to consume events from Kafka topic. Since event is in byte array format, we accept byte[] as parameter.
    @KafkaListener(topics = "patient", groupId = "notification-service-v1")
    public void consumeEvent(byte[] event){
        System.out.println("Anurag: Inside Kafka Consumer class of notification service");
        try {
            patient.events.PatientEvent patientEvent = patient.events.PatientEvent.parseFrom(event);
            System.out.println("Inside kafka consumer  notification service, Patient Details : " + patientEvent);
         //    Perform any business logic with the consumed event here


            System.out.println(" Anurag Consumed event: notification service" + patientEvent);
            // Send welcome email using EmailService

           emailService.sendWelcomeEmail(patientEvent.getEmail(),patientEvent.getName());
            System.out.println(" Welcome email sent to: " + patientEvent.getName());

        }  catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new RuntimeException(e);
        }
    }
}
