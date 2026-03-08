package com.waras.email_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class EmailRequest {
    @NotBlank(message = "Pengirim email tidak boleh kosong")
    private String senderEmail;

    @NotBlank(message = "Password pengirim tidak boleh kosong")
    private String senderPassword;

    @NotBlank(message = "Penerima email To tidak boleh kosong")
    private String receiverTo;
    private String receiverCc;
    private String receiverBcc;

    @NotBlank(message = "Subjek tidak boleh kosong")
    private String subject;

    @NotNull(message = "Body tidak boleh kosong")
    private Object body;
}

