package com.appointments.patient_appointment.dto.response;

import com.appointments.patient_appointment.model.AppointmentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record AppointmentResponse(
        UUID id,
        UUID patientId,
        UUID slotId,
        AppointmentStatus status,
        String notes,
        LocalDateTime createdAt
) {}
