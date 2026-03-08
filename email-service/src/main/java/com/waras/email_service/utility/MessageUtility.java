package com.waras.email_service.utility;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class MessageUtility {
    public static ResponseEntity<Map<String,Object>> error(
        String errorType,
        HttpStatus httpStatus,
        int status,
        String msg
    ) {
        return ResponseEntity.status(httpStatus).body(
            Map.of(
                "timestamp", LocalDateTime.now(),
                "status", status,
                "error", errorType,
                "message", msg
            )
        );
    }
}
