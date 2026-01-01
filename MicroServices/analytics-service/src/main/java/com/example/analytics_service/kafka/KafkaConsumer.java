package com.example.analytics_service.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Service
public class KafkaConsumer {
    // Method to consume events from Kafka topic. Since event is in byte array format, we accept byte[] as parameter.
    @KafkaListener(topics = "patient", groupId = "analytics-service-v3")
    public void consumeEvent(byte[] event){
        System.out.println("Anurag: Inside Kafka Consumer class");
        try {
            PatientEvent patientEvent = PatientEvent.parseFrom(event);
            System.out.println("Inside kafka consumer , Patient Details : " + patientEvent);
            // Perform any business logic with the consumed event here


            System.out.println(" Anurag Consumed event: " + patientEvent);
        } catch (InvalidProtocolBufferException e) {
           System.out.println("ERROR : Unable to consume event : - " + e.getMessage());
        }
    }
}
