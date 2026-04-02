package com.appointments.patient_appointment.service;

import com.appointments.patient_appointment.exception.ResourceNotFoundException;
import com.appointments.patient_appointment.model.Doctor;
import com.appointments.patient_appointment.repo.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;

    @Transactional
    public Doctor createDoctor(Doctor doctor){
        return doctorRepository.save(doctor);
    }

    public Doctor getDoctorById(UUID id){
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
    }

    public List<Doctor> getAllActiveDoctors(){
        return doctorRepository.findByActiveTrue();
    }

    @Transactional
    public Doctor updateDoctor(UUID id, Doctor updated){
        Doctor doctor = getDoctorById(id);

        doctor.setEmail(updated.getEmail());
        doctor.setSpecialization(updated.getSpecialization());
        doctor.setFirstName(updated.getFirstName());
        doctor.setLastName(updated.getLastName());

        return doctorRepository.save(doctor);
    }

    @Transactional
    public Doctor deactivateDoctor(UUID id){
        Doctor doctor = getDoctorById(id);

        doctor.setActive(false);

        return doctorRepository.save(doctor);
    }

}
