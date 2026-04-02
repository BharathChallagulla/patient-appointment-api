package com.appointments.patient_appointment.dto.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateSlotRequest(
        @NotNull UUID doctorId,
        @NotNull LocalDateTime startTime,
        @NotNull LocalDateTime endTime
) {}
