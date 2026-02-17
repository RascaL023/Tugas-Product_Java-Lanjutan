package com.waras.sales_service.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.waras.sales_service.entity.Sale;
import com.waras.sales_service.repository.SaleRepository;
import com.waras.sales_service.service.SaleService;

@Service
public class SaleServiceImpl implements SaleService {
    @Autowired SaleRepository saleRepository;

    public Sale getById(Long id) {
        return saleRepository.findById(id)
            .orElseThrow(() -> new RuntimeException(
                "Penjualan dengan id " +id+ "tidak ditemukan"
            ));
    }
}
