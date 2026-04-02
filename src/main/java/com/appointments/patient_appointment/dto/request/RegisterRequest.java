package com.appointments.patient_appointment.dto.request;

import com.appointments.patient_appointment.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequest(
        @NotBlank String username,
        @NotBlank String password,
        @NotNull Role role
        )
{}
