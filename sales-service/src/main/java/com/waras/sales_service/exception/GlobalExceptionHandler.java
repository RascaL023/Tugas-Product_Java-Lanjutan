package com.waras.sales_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
            ex.getStatusCode().is4xxClientError() ? "Client err" : "Server err", 
            ex.getStatusCode(), 
            // Integer.parseInt(ex. getStatusText()), 
            69,
            ex.getResponseBodyAsString()
        );
    }
}
