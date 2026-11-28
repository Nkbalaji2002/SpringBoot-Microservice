package org.example.studentservice.dto;

import java.util.UUID;

public record DepartmentDTO(
        UUID departmentId,

        String departmentName,

        String HOD,

        String location,

        boolean isNbaAccredited
) {
}
