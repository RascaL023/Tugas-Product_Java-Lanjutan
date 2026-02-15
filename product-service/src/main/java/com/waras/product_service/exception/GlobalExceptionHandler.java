package com.waras.product_service.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.waras.product_service.util.MessageUtil;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(
        ProductNotFoundException ex
    ) {
        return MessageUtil.error(
            "Not Found", 
            HttpStatus.NOT_FOUND,
            404,
            ex.getMessage()
        );
    }

    @ExceptionHandler(ProductNotEnoughException.class)
    public ResponseEntity<Map<String, Object>> handleNotEnough(
        ProductNotEnoughException ex
    ) {
        return MessageUtil.error(
            "Conflict", 
            HttpStatus.CONFLICT, 
            409, 
            ex.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
        MethodArgumentNotValidException ex
    ) {
        var errors = ex.getBindingResult().getFieldErrors().stream()
            .map(fe -> Map.of(
                "field", fe.getField(),
                "message", fe.getDefaultMessage()
            )).toList();

        return ResponseEntity.badRequest().body(
            Map.of(
                "status", 400,
                "error", "Bad Request",
                "message", "Validation failed",
                "errors", errors
            )
        );
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleOther(Exception ex) {
        return MessageUtil.error(
            "Internal Server Error", 
            HttpStatus.INTERNAL_SERVER_ERROR, 
            500, 
            ex.getMessage()
        );
    }
}
