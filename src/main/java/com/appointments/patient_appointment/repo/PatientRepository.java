package com.appointments.patient_appointment.repo;

import com.appointments.patient_appointment.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {
    //find patients by email
    Patient findByEmail(String email);
}
