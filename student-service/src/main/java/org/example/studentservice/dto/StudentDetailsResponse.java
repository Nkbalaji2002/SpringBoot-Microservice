package org.example.studentservice.dto;

import java.util.UUID;

public record StudentDetailsResponse(
        UUID studentId,
        String studentName,
        String studentEmail,
        DepartmentDTO student_department
) {
}
