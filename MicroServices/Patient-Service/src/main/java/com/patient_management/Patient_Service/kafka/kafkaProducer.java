package com.patient_management.Patient_Service.kafka;

import com.patient_management.Patient_Service.Model.Patient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Slf4j
@Service
public class kafkaProducer {
    private final KafkaTemplate<String,byte[]> kafkaTemplate;
    public kafkaProducer(KafkaTemplate<String, byte[]> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    //Sending message to kafka topic in protobuf format
    public void sendEvent(Patient patient){
        PatientEvent patientEvent = PatientEvent.newBuilder()
                .setPatientId(patient.getId().toString())
                .setName(patient.getName())
                .setEmail(patient.getEmail())
                .setEventType("PATIENT_CREATED")
                .build();

        try {
            System.out.println("before : Anurag :MEssage sent to kafka topic 'patient' for patient id: " + patient.getId().toString());
            kafkaTemplate.send("patient",patientEvent.toByteArray());
            System.out.println("MEssage sent to kafka topic 'patient' for patient id: " + patient.getId().toString());
        }
        catch (Exception e){
            //log.error("Error while sending patient event to kafka: {}", e.getMessage());
            System.out.println("Error while sending patient event to kafka: "+ e.getMessage());
        }

    }

}
