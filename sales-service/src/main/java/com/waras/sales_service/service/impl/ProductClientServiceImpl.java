package com.waras.sales_service.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.waras.sales_service.dto.response.ProductClientResponse;
import com.waras.sales_service.service.ProductClientService;

@Service
public class ProductClientServiceImpl implements ProductClientService {
    private WebClient webClient = WebClient.builder()
        .baseUrl("http://localhost:8080/api/products").build();

    public ProductClientResponse getById(Long id) {
        ProductClientResponse res = webClient.get()
            .uri("/{id}", id)
            .retrieve()
            .bodyToMono(ProductClientResponse.class)
            .block();

        return res;
    }
}
