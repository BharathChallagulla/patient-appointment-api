package com.appointments.patient_appointment.dto.response;

import java.util.UUID;

public record DoctorResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String specialization,
        boolean active
) {}
