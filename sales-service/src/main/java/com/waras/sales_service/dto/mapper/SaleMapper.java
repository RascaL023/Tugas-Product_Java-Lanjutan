package com.waras.sales_service.dto.mapper;

import java.time.LocalDateTime;

import com.waras.sales_service.dto.request.SaleRequest;
import com.waras.sales_service.dto.response.SaleResponse;
import com.waras.sales_service.entity.Sale;

public class SaleMapper {
    public static Sale toEntity(SaleRequest request) {
        Sale sale = new Sale();
        sale.setProductId(request.getProductId());
        sale.setQty(request.getQty());
        sale.setDate(LocalDateTime.now());
        
        return sale;
    }

    public static SaleRequest toRequest(Sale sale) {
        SaleRequest request = new SaleRequest();
        request.setProductId(sale.getProductId());
        request.setQty(sale.getQty());

        return request;
    }

    public static SaleResponse toResponse(Sale sale) {
        SaleResponse response = new SaleResponse();
        response.setId(sale.getId());
        response.setDate(sale.getDate());
        response.setQty(sale.getQty());
        // response.setTotal(sale.getTotal());

        return response;
    }
}
