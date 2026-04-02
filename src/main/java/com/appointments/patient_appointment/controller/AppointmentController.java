package com.appointments.patient_appointment.controller;

import com.appointments.patient_appointment.dto.request.CreateAppointmentRequest;
import com.appointments.patient_appointment.dto.response.AppointmentResponse;
import com.appointments.patient_appointment.model.Appointment;
import com.appointments.patient_appointment.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping("/")
    public ResponseEntity<AppointmentResponse> bookAppointment(@RequestBody @Valid CreateAppointmentRequest request){
        Appointment appointment = appointmentService.bookAppointment(
                    request.patientId(),
                    request.slotId(),
                    request.notes()
            );

        AppointmentResponse response = mapAppointmentResponse(appointment);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/cancel/{id}")
    public ResponseEntity<AppointmentResponse> cancelAppointment(@PathVariable UUID id){
        Appointment cancelledAppointment = appointmentService.cancelAppointment(id);

        return ResponseEntity.ok(
                mapAppointmentResponse(cancelledAppointment)
        );
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<AppointmentResponse>> getAppointmentsByPatient(@PathVariable UUID patientId){
        List<Appointment> appointments = appointmentService.getAppointmentsByPatient(patientId);

        List<AppointmentResponse> responses =  appointments
                .stream()
                .map(this::mapAppointmentResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @PatchMapping("/complete/{id}")
    public ResponseEntity<AppointmentResponse> completeAppointment(@PathVariable UUID id){
        Appointment appointment = appointmentService.completeAppointment(id);

        return ResponseEntity.ok(
                mapAppointmentResponse(appointment)
        );
    }

    private AppointmentResponse mapAppointmentResponse(Appointment appointment){
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getPatient().getId(),
                appointment.getSlot().getId(),
                appointment.getStatus(),
                appointment.getNotes(),
                appointment.getCreatedAt()
        );
    }
}
