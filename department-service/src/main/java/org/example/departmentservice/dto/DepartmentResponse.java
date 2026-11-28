package org.example.departmentservice.dto;

import java.util.UUID;

public record DepartmentResponse(
        UUID departmentId,

        String departmentName,

        String HOD,

        String location,

        boolean isNbaAccredited
) {
}
