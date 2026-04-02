package com.appointments.patient_appointment.dto.response;

public record ErrorResponse(
        String message,
        int status,
        java.time.LocalDateTime timestamp
) {}