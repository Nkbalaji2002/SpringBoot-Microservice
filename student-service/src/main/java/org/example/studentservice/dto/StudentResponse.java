package org.example.studentservice.dto;

import java.util.UUID;

public record StudentResponse(
         UUID id,
         String name,
         String email,
         UUID departmentId
) {
}
