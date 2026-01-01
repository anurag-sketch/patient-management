package com.patient_management.Patient_Service.controller;

import com.patient_management.Patient_Service.dto.PatientRequestDTO;
import com.patient_management.Patient_Service.dto.PatientResponseDTO;
import com.patient_management.Patient_Service.dto.validators.CreatePatientValidationGroup;
import com.patient_management.Patient_Service.metrice.PatientMetricsService;
import com.patient_management.Patient_Service.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import lombok.Builder;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")

//Below annotation is used for Swagger documentation
@Tag(name = "Patient Management", description = "APIs for managing patients")
public class PatientController {

    private final PatientService patientService;
    private final PatientMetricsService patientMetricsService;

    public PatientController(PatientService patientService, PatientMetricsService patientMetricsService) {

        this.patientService = patientService;
        this.patientMetricsService = patientMetricsService;
    }

    // End point to get all patients
    @GetMapping
    // Below annotation is used for Swagger documentation
    @Operation(summary = "Get all patients")
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {
        List<PatientResponseDTO> patients = patientService.getPatients();
        return ResponseEntity.ok(patients);
    }

    // End point to create a new patient
    // Validated is used to validate based on group specified in the annotation
    @PostMapping
    @Operation(summary = "Create a new patient")
    public ResponseEntity<PatientResponseDTO> createPatient(@Validated({Default.class, CreatePatientValidationGroup.class})  @RequestBody PatientRequestDTO patientRequestDTO) {
        PatientResponseDTO createdPatient = patientService.createPatient(patientRequestDTO);

        // Increment the patient created metric
        //Convert DOB string to age
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate  dob = LocalDate.parse(patientRequestDTO.getDateOfBirth(), dtf);
        int age = LocalDate.now().getYear() - dob.getYear();
        System.out.println("Anurag Age is: " + age);
        patientMetricsService.incrementAgeGroup(age);

        return ResponseEntity.ok(createdPatient);
    }

    // End point to update patient details
    //Validated is used to validate based on group specified in the annotation. We are only
    // validating against Default group here as registeredDate is not mandatory during update
    @PutMapping("/{id}")
    @Operation(summary = "Update patient details")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id, @Validated({Builder.Default.class}) @RequestBody PatientRequestDTO patientRequestDTO) {
        PatientResponseDTO updatedPatient = patientService.updatePatient(id, patientRequestDTO);
        return ResponseEntity.ok(updatedPatient);
    }

    //End point to delete a patient
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a patient")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
