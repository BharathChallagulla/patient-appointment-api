package com.appointments.patient_appointment.repo;

import com.appointments.patient_appointment.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {
    //find appointments by patient id
    List<Appointment> findByPatientId(UUID patient_id);
}
