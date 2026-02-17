package com.waras.sales_service.service;

import org.springframework.stereotype.Service;

import com.waras.sales_service.dto.response.ProductClientResponse;

@Service
public interface ProductClientService {
    ProductClientResponse getById(Long id);
    void reduceStockProduct(Long id, Integer remainingStock);
}
