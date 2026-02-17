package com.waras.sales_service.service.impl;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.waras.sales_service.dto.mapper.SaleMapper;
import com.waras.sales_service.dto.response.ProductClientResponse;
import com.waras.sales_service.dto.response.SaleResponse;
import com.waras.sales_service.entity.Sale;
import com.waras.sales_service.repository.SaleRepository;
import com.waras.sales_service.service.SaleService;

@Service
public class SaleServiceImpl implements SaleService {
    @Autowired SaleRepository saleRepository;
    private final WebClient webClient = WebClient.builder()
        .baseUrl("http://localhost:8080/api/products").build();

    public SaleResponse getById(Long id) {
        Sale sale = saleRepository.findById(id)
            .orElseThrow(() -> new RuntimeException(
                "Penjualan dengan id " +id+ "tidak ditemukan"
            ));

        ProductClientResponse productResponse = getProductById(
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

        try {
            Number currency = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
                .parse(productResponse.getPrice());

            response.setTotal(currency.longValue() * response.getQty());
            return response;
        } catch (Exception e) {
            throw new RuntimeException("Gagal parsing");
        }
    }

    public ProductClientResponse getProductById(Long id) {
        // try {
        ProductClientResponse res = webClient.get()
            .uri("/{id}", id)
            .retrieve()
            .bodyToMono(ProductClientResponse.class)
            .block();

        return res;
        // } catch (Exception e) {
        //     System.out.println("Error message: " + e.getMessage());
        //     System.out.println("Reason" + e.getCause());
        //
        //     if (e.getCause() != null && e.getCause().toString().contains("Connection refused")) {
        //         return new ResponseEntity<>("Koneksi ke service gagal", HttpStatus.SERVICE_UNAVAILABLE);
        //     }
        //     
        //     return new ResponseEntity<>("Gagal karena hal lain", HttpStatus.NOT_FOUND);
        // }

    }
}
