package com.appointments.patient_appointment.repo;

import com.appointments.patient_appointment.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

public interface DoctorRepository extends JpaRepository<Doctor, UUID> {
    // find doctors who are active
    List<Doctor> findByActiveTrue();
}
