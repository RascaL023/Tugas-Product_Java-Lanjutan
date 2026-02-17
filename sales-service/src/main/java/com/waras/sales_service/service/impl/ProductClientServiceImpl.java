package com.waras.sales_service.service.impl;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import com.waras.sales_service.dto.response.ProductClientResponse;
import com.waras.sales_service.service.ProductClientService;

@Service
@Transactional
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

    public void reduceStockProduct(Long id, Integer remainingStock) {
        webClient.patch()
            .uri("/{id}", id)
            .bodyValue(Map.of("stock", remainingStock))
            .retrieve()
            .toBodilessEntity()
            .block();
    }
}
