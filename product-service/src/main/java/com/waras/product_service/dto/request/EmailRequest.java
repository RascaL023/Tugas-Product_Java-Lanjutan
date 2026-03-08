package com.waras.product_service.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
// import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class EmailRequest {
    // @NotBlank(message = "Subjek tidak boleh kosong")
    @JsonProperty("subject")
    private String subject;
    
    // @NotBlank(message = "Email penerima tidak boleh kosong")
    @JsonProperty("senderEmail")
    private String senderEmail;

    // @NotBlank(message = "Password pengirim tidak boleh kosong")
    @JsonProperty("senderPassword")
    private String senderPass;

    // @NotBlank(message = "Email penerima To tidak boleh kosong")
    @JsonProperty("receiverTo")
    private String receiverEmailTo;

    // @NotBlank(message = "Body tidak boleh kosong")
    @JsonProperty("body")
    private String body;
}
