package org.example.departmentservice.payload;

import java.time.Instant;

public record ApiResponse<T>(
        Instant timeStamp,
        int status,
        String message,
        T data
) {
}
