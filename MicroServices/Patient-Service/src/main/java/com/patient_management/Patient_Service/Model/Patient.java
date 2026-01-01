package com.patient_management.Patient_Service.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Patient {

    @Id // Primary key
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotNull // Ensure name is not null
    private String name;

    @NotNull
    @Email
    @Column(unique = true)  // Ensure email uniqueness
    private String email;

    @NotNull // Ensure address is not null
    private String address;

    @NotNull // Ensure date of birth is not null
    private LocalDate dateOfBirth;

    @NotNull // Ensure registered date is not null
    private LocalDate RegisteredDate;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDate getRegisteredDate() {
        return RegisteredDate;
    }

    public void setRegisteredDate(LocalDate registeredDate) {
        RegisteredDate = registeredDate;
    }

}
