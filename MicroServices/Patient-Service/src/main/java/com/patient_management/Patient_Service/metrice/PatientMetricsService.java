package com.patient_management.Patient_Service.metrice;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class PatientMetricsService {

    private final MeterRegistry meterRegistry;
    public PatientMetricsService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }
    public void incrementAgeGroup(int age){
        String group;
        if(age<=18) group = "0-18";
        else if(age<=35) group = "19-35";
        else if(age<=50) group = "36-50";
        else if(age<=65) group = "51-65";
        else group = "66+";
            meterRegistry.counter("patients.by.age.group", "ageGroup", group).increment();
    }
}
