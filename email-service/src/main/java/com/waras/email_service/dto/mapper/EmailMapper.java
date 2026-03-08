package com.waras.email_service.dto.mapper;

import com.waras.email_service.dto.request.EmailRequest;
import com.waras.email_service.dto.response.EmailResponse;

public class EmailMapper {
    public static EmailResponse toResponse(EmailRequest request) {
        String cc = request.getReceiverCc();
        cc = cc == null ? "" : cc;

        String bcc = request.getReceiverCc();
        bcc = bcc == null ? "" : bcc;

        return new EmailResponse(
            request.getSenderEmail(), 
            request.getReceiverTo(), 
            cc.isBlank() ? 
                " - " : cc, 
            bcc.isBlank() ?
                " - " : bcc, 
            request.getSubject()
        );
    }
}
