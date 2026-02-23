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
import com.waras.sales_service.dto.request.SalePatchRequest;
import com.waras.sales_service.dto.request.SaleRequest;
import com.waras.sales_service.dto.response.ProductClientResponse;
import com.waras.sales_service.dto.response.SaleResponse;
import com.waras.sales_service.entity.Sale;
import com.waras.sales_service.exception.SaleNotFoundException;
import com.waras.sales_service.repository.SaleRepository;
import com.waras.sales_service.service.SaleService;

@Service
public class SaleServiceImpl implements SaleService {
    @Autowired SaleRepository saleRepository;
    @Autowired ProductClientServiceImpl pClientServiceImpl;

    private void proceedStock(
        ProductClientResponse product,
        Sale sale
    ) {
        Integer remainingStock = product.getStock() - sale.getQty();
        if (remainingStock < 0)
            throw new RuntimeException("Stok tidak mencukupi");

        try {
            pClientServiceImpl.reduceStockProduct(
                sale.getProductId(), remainingStock
            );
        } catch (Exception e) { 
            throw new RuntimeException("Gagal update stock produk: " + e.getMessage());
        }
    }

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

    private Sale getRawById(Long id) {
        return saleRepository.findById(id)
            .orElseThrow(() -> new SaleNotFoundException(
                "Penjualan dengan id " +id+ " tidak ditemukkan"
            )
        );
    }

    private void updateSale(Sale sale, SaleResponse response) {
        ProductClientResponse product = pClientServiceImpl.getById(
            sale.getProductId()
        );

        proceedStock(product, sale);
        sale.setTotal(
            sale.getQty() * parseProductPrice(product).longValue()
        );

        response = enrichResponse(response, product);
    }

    private SaleResponse enrichResponse(
        SaleResponse response,
        ProductClientResponse product
    ) {
        response.setRemainingStock(
            product.getStock() -  response.getQty()
        );
        response.setProducts(
            Map.of(product.getId(), product.getName())
        );

        long price =  parseProductPrice(product).longValue();
        response.setTotal(price * response.getQty());

        return response;
    }



    @Transactional
    public SaleResponse add(SaleRequest request) {
        Sale sale = SaleMapper.toEntity(request);
        ProductClientResponse product = 
            pClientServiceImpl.getById(sale.getProductId());

        proceedStock(product, sale);
        
        sale.setDeleted(false);
        sale.setDate(LocalDateTime.now());
        sale.setTotal(
            parseProductPrice(product).longValue() * sale.getQty()
        );

        SaleResponse saleResponse = SaleMapper.toResponse(
            saleRepository.save(sale)
        );

        return enrichResponse(saleResponse, product);
    }

    public SaleResponse getById(Long id) {
        Sale sale = saleRepository.findById(id)
            .orElseThrow(() -> new SaleNotFoundException(
                "Penjualan dengan id " +id+ " tidak ditemukan"
            ));

        ProductClientResponse productResponse = 
            pClientServiceImpl.getById(
                sale.getProductId()
            );

        SaleResponse response = SaleMapper.toResponse(sale);

        return enrichResponse(response, productResponse);
    }


    public SaleResponse patchUpdate(
        Long id,
        SalePatchRequest request
    ) {
        Sale sale = getRawById(id);

        if (request.getProductId() != null)
            sale.setProductId(request.getProductId());
        if (request.getQty() != null)
            sale.setQty(request.getQty());
        if (request.getDeleted() != null)
            sale.setDeleted(request.getDeleted());

        SaleResponse response = SaleMapper.toResponse(sale);
        updateSale(sale, response);

        saleRepository.save(sale);
        return response;
    }


    public void deleteById(Long id) {
        Sale sale = getRawById(id);
        sale.setDeleted(true);
        saleRepository.save(sale);
    }
}
