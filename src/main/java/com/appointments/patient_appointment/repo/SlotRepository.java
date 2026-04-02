package com.appointments.patient_appointment.repo;

import com.appointments.patient_appointment.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

public interface SlotRepository extends JpaRepository<Slot, UUID> {
    //find slots where doctors are not booked
    List<Slot> findByDoctorIdAndIsBookedFalse(UUID doctorId);

    //find all doctors by id
    List<Slot> findByDoctorId(UUID doctorId);
}
