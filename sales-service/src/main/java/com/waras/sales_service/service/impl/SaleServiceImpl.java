package com.waras.sales_service.service.impl;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.waras.sales_service.dto.mapper.SaleMapper;
import com.waras.sales_service.dto.request.SaleRequest;
import com.waras.sales_service.dto.response.ProductClientResponse;
import com.waras.sales_service.dto.response.SaleResponse;
import com.waras.sales_service.entity.Sale;
import com.waras.sales_service.repository.SaleRepository;
import com.waras.sales_service.service.SaleService;

@Service
public class SaleServiceImpl implements SaleService {
    @Autowired SaleRepository saleRepository;
    @Autowired ProductClientServiceImpl pClientServiceImpl;

    private Number parseProductPrice(
        ProductClientResponse productResponse
    ) {
        try {
            Number currency = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
            .parse(productResponse.getPrice());

            return currency;
        } catch (ParseException e) {
            throw new RuntimeException("Error menghitung total");
        }
    }

    public Sale add(SaleRequest request) {
        Sale sale = SaleMapper.toEntity(request);
        ProductClientResponse productClientResponse = 
            pClientServiceImpl.getById(sale.getProductId());


    }

    public SaleResponse getById(Long id) {
        Sale sale = saleRepository.findById(id)
            .orElseThrow(() -> new RuntimeException(
                "Penjualan dengan id " +id+ " tidak ditemukan"
            ));

        ProductClientResponse productResponse = 
            pClientServiceImpl.getById(
                sale.getProductId()
            );

        SaleResponse response = SaleMapper.toResponse(sale);
        response.setProducts(Map.of(
            productResponse.getId(), 
            productResponse.getName()
        ));
        response.setRemainingStock(
            productResponse.getStock() - sale.getQty()
        );

        long price =  parseProductPrice(productResponse).longValue();
        response.setTotal(price * sale.getQty());
        return response;
    }
}
