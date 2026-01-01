package com.patient_management.Patient_Service.mapper;

import com.patient_management.Patient_Service.Model.Patient;
import com.patient_management.Patient_Service.dto.PatientRequestDTO;
import com.patient_management.Patient_Service.dto.PatientResponseDTO;

import java.time.LocalDate;

public class PatientMapper {
    // For converting Patient entity to PatientResponseDTO
    public static PatientResponseDTO toDTO(Patient patient) {
        PatientResponseDTO dto = new PatientResponseDTO();
        dto.setId(patient.getId().toString());
        dto.setName(patient.getName());
        dto.setEmail(patient.getEmail());
        dto.setAddress(patient.getAddress());
        dto.setDateOfBirth(patient.getDateOfBirth().toString());
        return dto;
    }

    //For converting PatientRequestDTO to Patient entity
    public static Patient toModel(PatientRequestDTO PatientRequestDTO) {
        Patient dto = new Patient();
        dto.setName(PatientRequestDTO.getName());
        dto.setEmail(PatientRequestDTO.getEmail());
        dto.setAddress(PatientRequestDTO.getAddress());
        dto.setDateOfBirth(LocalDate.parse(PatientRequestDTO.getDateOfBirth()));
        dto.setRegisteredDate(LocalDate.parse(PatientRequestDTO.getRegisteredDate()));
        return dto;
    }
}
