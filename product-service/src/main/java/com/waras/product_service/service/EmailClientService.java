package com.waras.product_service.service;

import org.springframework.stereotype.Service;

import com.waras.product_service.dto.request.EmailRequest;

@Service
public interface EmailClientService {
    void sendEmail(EmailRequest request);
}
