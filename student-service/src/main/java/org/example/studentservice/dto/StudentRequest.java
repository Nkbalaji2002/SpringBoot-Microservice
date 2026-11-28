package org.example.studentservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record StudentRequest(
        @NotNull(message = "Student name is required")
        String name,

        @Email(message = "Student email is required")
        String email,

        @NotNull(message = "Student Department Id is required")
        UUID departmentId
) {}
