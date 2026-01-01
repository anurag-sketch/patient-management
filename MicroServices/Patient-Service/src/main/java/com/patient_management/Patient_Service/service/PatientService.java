package com.patient_management.Patient_Service.service;

import com.patient_management.Patient_Service.Model.Patient;
import com.patient_management.Patient_Service.dto.PatientRequestDTO;
import com.patient_management.Patient_Service.dto.PatientResponseDTO;
import com.patient_management.Patient_Service.exception.EmailAlreadyExistsException;
import com.patient_management.Patient_Service.exception.PatientNotFoundException;
import com.patient_management.Patient_Service.grpc.BillingServiceGrpcClient;
import com.patient_management.Patient_Service.kafka.kafkaProducer;
import com.patient_management.Patient_Service.mapper.PatientMapper;
import com.patient_management.Patient_Service.repository.PatientRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final BillingServiceGrpcClient billingServiceGrpcClient;
    private final kafkaProducer kafkaProducer;

    public PatientService(PatientRepository patientRepository,BillingServiceGrpcClient billingServiceGrpcClient, kafkaProducer kafkaProducer) {
        this.patientRepository = patientRepository;
        this.billingServiceGrpcClient = billingServiceGrpcClient;
        this.kafkaProducer = kafkaProducer;
    }

    // For getting all patients
    public List<PatientResponseDTO> getPatients() {
        List<Patient> patients = patientRepository.findAll();

        // Converting each Patient entity to PatientResponseDTO
        List<PatientResponseDTO> patientResponseDTOS = patients.stream().map(patient -> PatientMapper.toDTO(patient)).toList();
        return patientResponseDTOS;
    }

    // For creating a new patient
    public PatientResponseDTO createPatient(PatientRequestDTO PatientRequestDTO) {
        // Check if email already exists
        if (patientRepository.existsByEmail(PatientRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists " + PatientRequestDTO.getEmail());
        }
        Patient patient = patientRepository.save(PatientMapper.toModel(PatientRequestDTO));

        // Call to Billing Service to create billing account for the new patient
        billingServiceGrpcClient.createBillingAccount(patient.getId().toString(), patient.getName(), patient.getEmail());

        //Sending message to kafka topic "patient" about new patient creation
        kafkaProducer.sendEvent(patient);


        return PatientMapper.toDTO(patient);
    }

    // For updating patient details
    public PatientResponseDTO updatePatient(UUID Id, PatientRequestDTO PatientRequestDTO) {
        // Check if patient with given id exists
        Patient existingPatient = patientRepository.findById(Id).orElseThrow(() -> new PatientNotFoundException("Patient not found with id: " + Id));

        if (patientRepository.existsByEmailAndIdNot(PatientRequestDTO.getEmail(), Id)) {
            throw new EmailAlreadyExistsException("Email already exists " + PatientRequestDTO.getEmail());
        }
        // Update patient details
        existingPatient.setName(PatientRequestDTO.getName());
        existingPatient.setEmail(PatientRequestDTO.getEmail());
        existingPatient.setAddress(PatientRequestDTO.getAddress());
        existingPatient.setDateOfBirth(java.time.LocalDate.parse(PatientRequestDTO.getDateOfBirth()));
       // existingPatient.setRegisteredDate(java.time.LocalDate.parse(PatientRequestDTO.getRegisteredDate()));

        Patient updatedPatient = patientRepository.save(existingPatient);
        return PatientMapper.toDTO(updatedPatient);
    }

    // For Deleting a patient
    public void deletePatient(UUID Id) {
        // Deleting the patient by id
         patientRepository.deleteById(Id);

    }
}
