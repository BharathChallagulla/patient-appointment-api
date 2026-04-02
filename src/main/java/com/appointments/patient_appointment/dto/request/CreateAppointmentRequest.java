package com.appointments.patient_appointment.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateAppointmentRequest(
        @NotNull UUID patientId,
        @NotNull UUID slotId,
        String notes
) {}
