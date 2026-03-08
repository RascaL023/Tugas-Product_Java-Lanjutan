package com.waras.email_service.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.waras.email_service.utility.MessageUtility;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(
        MethodArgumentNotValidException e
    ) {
        var errors = e.getBindingResult().getFieldErrors()
            .stream().map(field -> Map.of(
                "field", field.getField(),
                "message", field.getDefaultMessage()
        )).toList();

        return ResponseEntity.badRequest().body(
            Map.of(
                "status", 400,
                "error", "Bad Request",
                "message", "Validation error",
                "errors", errors
            )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleOther(Exception ex) {
        return MessageUtility.error(
            "Internal Server Error", 
            HttpStatus.INTERNAL_SERVER_ERROR, 
            500, 
            ex.getMessage()
        );
    }
}
