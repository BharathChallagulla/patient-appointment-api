package com.appointments.patient_appointment.service;

import com.appointments.patient_appointment.exception.ResourceNotFoundException;
import com.appointments.patient_appointment.model.Patient;
import com.appointments.patient_appointment.repo.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    @Transactional
    public Patient createPatient(Patient patient){
        return patientRepository.save(patient);
    }

    public Patient getPatientById(UUID id){
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
    }

    public List<Patient> getAllPatients(){
        return patientRepository.findAll();
    }

    @Transactional
    public Patient updatePatient(UUID id, Patient updated){
        Patient patient = getPatientById(id);

        patient.setEmail(updated.getEmail());
        patient.setPhone(updated.getPhone());
        patient.setFirstName(updated.getFirstName());
        patient.setLastName(updated.getLastName());
        patient.setDateOfBirth(updated.getDateOfBirth());

        return patientRepository.save(patient);
    }

    @Transactional
    public void deletePatient(UUID id){
        Patient patient = getPatientById(id);
        patientRepository.delete(patient);
    }
}
