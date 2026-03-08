package com.waras.email_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class EmailResponse {
    private String senderEmail;
    private String receiverTo;
    private String receiverCc;
    private String receiverBcc;

    private String subject;
}
