package org.example.studentservice.payload;

import java.time.Instant;

public record ApiResponse<T>(
        Instant timeStamp,
        int status,
        String message,
        T data
) {
}
