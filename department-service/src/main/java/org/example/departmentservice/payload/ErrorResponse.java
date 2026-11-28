package org.example.departmentservice.payload;

import java.time.Instant;

public record ErrorResponse(
        Instant timeStamp,
        int status,
        String error,
        String message
) {
}
