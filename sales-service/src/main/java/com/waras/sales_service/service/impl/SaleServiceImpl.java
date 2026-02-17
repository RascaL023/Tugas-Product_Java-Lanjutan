package com.waras.sales_service.service.impl;

import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Transactional
    public SaleResponse add(SaleRequest request) {
        Sale sale = SaleMapper.toEntity(request);
        ProductClientResponse product = 
            pClientServiceImpl.getById(sale.getProductId());

        Integer remainingStock = product.getStock() - sale.getQty();
        if (remainingStock < 0)
            throw new RuntimeException("Stok tidak mencukupi");
        
        sale.setDate(LocalDateTime.now());
        sale.setTotal(
            parseProductPrice(product).longValue() * sale.getQty()
        );
        try {
            pClientServiceImpl.reduceStockProduct(
                sale.getProductId(), remainingStock
            );
        } catch (Exception e) { 
            throw new RuntimeException("Gagal update stock produk: " + e.getMessage());
        }

        SaleResponse saleResponse = SaleMapper.toResponse(
            saleRepository.save(sale)
        );
        saleResponse.setRemainingStock(
            product.getStock() -  sale.getQty()
        );
        saleResponse.setProducts(
            Map.of(product.getId(), product.getName())
        );

        return saleResponse;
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
