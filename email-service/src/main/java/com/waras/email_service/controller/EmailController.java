package com.waras.email_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.waras.email_service.dto.request.EmailRequest;
import com.waras.email_service.service.EmailService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/emails")
public class EmailController {
    @Autowired EmailService emailService;

    @PostMapping
    public ResponseEntity<?> sendEmail(@Valid @RequestBody EmailRequest request) {
        try {
            return ResponseEntity.ok(
                emailService.sendEmail(request)
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                e.getMessage(), 
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
