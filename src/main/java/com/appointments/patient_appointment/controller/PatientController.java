package com.appointments.patient_appointment.controller;

import com.appointments.patient_appointment.dto.request.CreatePatientRequest;
import com.appointments.patient_appointment.dto.response.PatientResponse;
import com.appointments.patient_appointment.model.Patient;
import com.appointments.patient_appointment.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RequestMapping("/api/patients")
@RestController
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @PostMapping("/")
    public ResponseEntity<PatientResponse> createPatient(@RequestBody @Valid CreatePatientRequest request){
        Patient patient = Patient.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phone(request.phone())
                .dateOfBirth(request.dateOfBirth())
                .build();
        Patient saved = patientService.createPatient(patient);
        PatientResponse response = mapPatientResponse(saved);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> getPatientById(@PathVariable UUID id){
        Patient patient = patientService.getPatientById(id);
        PatientResponse response = mapPatientResponse(patient);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<List<PatientResponse>> getAllPatients(){
        List<Patient> patients = patientService.getAllPatients();

        List<PatientResponse> responses = patients
                .stream()
                .map(this::mapPatientResponse)
                .toList();

        return  ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponse> updatePatient(@PathVariable UUID id, @RequestBody @Valid CreatePatientRequest request){
        Patient updatedPatientDetails = Patient.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phone(request.phone())
                .dateOfBirth(request.dateOfBirth())
                .build();

        Patient updatedRecord = patientService.updatePatient(id, updatedPatientDetails);

        return ResponseEntity.ok(mapPatientResponse(updatedRecord));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id){
        patientService.deletePatient(id);

        return ResponseEntity.noContent().build();
    }

    private PatientResponse mapPatientResponse(Patient patient){
        return new PatientResponse(
                patient.getId(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getEmail(),
                patient.getPhone(),
                patient.getDateOfBirth()
        );
    }
}
