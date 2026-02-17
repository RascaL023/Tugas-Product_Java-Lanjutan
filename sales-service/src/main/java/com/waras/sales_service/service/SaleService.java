package com.waras.sales_service.service;

import org.springframework.stereotype.Service;

import com.waras.sales_service.entity.Sale;

@Service
public interface SaleService {
    Sale getById(Long id);
}
