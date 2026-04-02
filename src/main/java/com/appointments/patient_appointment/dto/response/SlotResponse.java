package com.appointments.patient_appointment.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record SlotResponse(
        UUID id,
        UUID doctorId,
        LocalDateTime startTime,
        LocalDateTime endTime,
        boolean isBooked
) {
}
