package com.waras.product_service.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.waras.product_service.dto.request.EmailRequest;
import com.waras.product_service.service.EmailClientService;

@Service
public class EmailClientServiceImpl implements EmailClientService {
    private WebClient webClient = WebClient.builder()
        .baseUrl("http://localhost:8200/emails").build();

    public void sendEmail(EmailRequest request) {
        webClient.post().uri("")
            .bodyValue(request)
            .retrieve()
            .bodyToMono(Void.class)
            .block();
    }
}
