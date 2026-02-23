package com.waras.sales_service.exception;

import java.text.ParseException;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.waras.sales_service.util.MessageUtil;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(WebClientRequestException.class)
    public ResponseEntity<?> handleConnectionError(
        WebClientRequestException ex
    ) {
        return MessageUtil.error(
            "Connection Error", 
            HttpStatus.SERVICE_UNAVAILABLE, 
            503, 
            ex.getMessage()
        );
    }

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<?> handleClientOrServerError(
        WebClientResponseException ex
    ) {
        return MessageUtil.error(
            ex.getStatusCode().is4xxClientError() ? 
                "Client error" : "Server error", 
            ex.getStatusCode(), 
            ex.getStatusCode().value(),
            ex.getResponseBodyAsString()
        );
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handleProductNotFound(
        ProductNotFoundException ex
    ) {
        return MessageUtil.error(
            "Not Found", 
            HttpStatus.NOT_FOUND, 
            404, 
            ex.getMessage()
        );
    }

    @ExceptionHandler(SaleNotFoundException.class)
    public ResponseEntity<?> handleSaleNotFound(
        SaleNotFoundException ex
    ) {
        return MessageUtil.error(
            "Not Found", 
            HttpStatus.NOT_FOUND, 
            404, 
            ex.getMessage()
        );
    }

    @ExceptionHandler(ParseException.class)
    public ResponseEntity<?> handleParseException(ParseException ex) {
        return MessageUtil.error(
            "Format harga tidak valid",
            HttpStatus.BAD_REQUEST,
            HttpStatus.BAD_REQUEST.value(),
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
    public ResponseEntity<?> handleOther(Exception ex) {
        return MessageUtil.error(
            "Internal Server Error", 
            HttpStatus.INTERNAL_SERVER_ERROR, 
            500, 
            ex.getMessage()
        );
    }
}
