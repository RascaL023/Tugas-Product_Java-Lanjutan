package com.waras.sales_service.service;

import org.springframework.stereotype.Service;

import com.waras.sales_service.dto.request.SalePatchRequest;
import com.waras.sales_service.dto.request.SaleRequest;
import com.waras.sales_service.dto.response.SaleResponse;

@Service
public interface SaleService {
    SaleResponse getById(Long id);
    SaleResponse add(SaleRequest request);
    SaleResponse patchUpdate(Long id, SalePatchRequest request);
    void deleteById(Long id);
}
