package com.appointments.patient_appointment.controller;

import com.appointments.patient_appointment.dto.request.CreateSlotRequest;
import com.appointments.patient_appointment.dto.response.SlotResponse;
import com.appointments.patient_appointment.model.Doctor;
import com.appointments.patient_appointment.model.Slot;
import com.appointments.patient_appointment.service.DoctorService;
import com.appointments.patient_appointment.service.SlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/slots")
@RequiredArgsConstructor
public class SlotController {
    private final SlotService slotService;
    private final DoctorService doctorService;

    @PostMapping("/")
    public ResponseEntity<SlotResponse> createSlot(@RequestBody @Valid CreateSlotRequest request){
        Doctor doctor = doctorService.getDoctorById((request.doctorId()));
        Slot createSlot = Slot
                .builder()
                .startTime(request.startTime())
                .endTime(request.endTime())
                .doctor(doctor)
                .build();

        Slot slot = slotService.createSlot(createSlot);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapSlotResponse(slot));
    }

    @GetMapping("/available/{doctorId}")
    public ResponseEntity<List<SlotResponse>> getAvailableSlotsByDoctor(@PathVariable UUID doctorId){
        List<Slot> slots = slotService.getAvailableSlotsByDoctor(doctorId);

        List<SlotResponse> response = slots
                .stream()
                .map(this::mapSlotResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    private SlotResponse mapSlotResponse(Slot slot){
        return new SlotResponse(
                slot.getId(),
                slot.getDoctor().getId(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.isBooked()
        );
    }
}
