package com.appointments.patient_appointment.controller;

import com.appointments.patient_appointment.dto.request.CreateDoctorRequest;
import com.appointments.patient_appointment.dto.response.DoctorResponse;
import com.appointments.patient_appointment.model.Doctor;
import com.appointments.patient_appointment.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/api/doctors")
@RestController
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @PostMapping("/")
    public ResponseEntity<DoctorResponse> createDoctor(@RequestBody @Valid CreateDoctorRequest request){
        Doctor toBeCreated = Doctor
                .builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .specialization(request.specialization())
                .build();

        Doctor saved = doctorService.createDoctor(toBeCreated);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapDoctorResponse(saved));

    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponse> getDoctorById(@PathVariable UUID id){
        Doctor doctor = doctorService.getDoctorById(id);

        return ResponseEntity.ok(
                mapDoctorResponse(doctor)
        );
    }

    @GetMapping("/")
    public ResponseEntity<List<DoctorResponse>> getAllActiveDoctors(){
        List<Doctor> activeDoctors = doctorService.getAllActiveDoctors();

        List<DoctorResponse> response =  activeDoctors
                .stream()
                .map(this :: mapDoctorResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponse> updateDoctor(@PathVariable UUID id, @RequestBody CreateDoctorRequest update){
        Doctor toBeUpdated = Doctor
                .builder()
                .firstName(update.firstName())
                .lastName(update.lastName())
                .email(update.email())
                .specialization(update.specialization())
                .build();

        Doctor doctor = doctorService.updateDoctor(id, toBeUpdated);

        return ResponseEntity.ok(
                mapDoctorResponse(doctor)
        );
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<DoctorResponse> deActivateDoctor(@PathVariable UUID id){
        Doctor doctor = doctorService.deactivateDoctor(id);

        return ResponseEntity.ok(
                mapDoctorResponse(doctor)
        );
    }

    private DoctorResponse mapDoctorResponse(Doctor doctor){
        return new DoctorResponse(
                doctor.getId(),
                doctor.getFirstName(),
                doctor.getLastName(),
                doctor.getEmail(),
                doctor.getSpecialization(),
                doctor.isActive()
        );
    }
}
