package com.waras.email_service.service;

import com.waras.email_service.dto.request.EmailRequest;
import com.waras.email_service.dto.response.EmailResponse;

public interface EmailService {
    public EmailResponse sendEmail(EmailRequest request) throws Exception;
}

