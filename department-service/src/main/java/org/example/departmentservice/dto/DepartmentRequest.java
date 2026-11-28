package org.example.departmentservice.dto;

import jakarta.validation.constraints.NotBlank;

public record DepartmentRequest(
        @NotBlank(message = "Department Name is required")
        String departmentName,

        @NotBlank(message = "HOD is required")
        String HOD,

        @NotBlank(message = "Location is required")
        String location,

        boolean isNbaAccredited
) {
}
