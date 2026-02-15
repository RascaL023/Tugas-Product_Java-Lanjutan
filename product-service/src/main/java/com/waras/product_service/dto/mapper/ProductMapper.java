package com.waras.product_service.dto.mapper;

import java.text.NumberFormat;
import java.util.Locale;

import com.waras.product_service.dto.request.ProductRequest;
import com.waras.product_service.dto.response.ProductResponse;
import com.waras.product_service.entity.Product;


public class ProductMapper {
    public static Product toEntity(ProductRequest req) {
        Product product = new Product();
        product.setName(req.getName());
        product.setDescription(req.getDescription());
        product.setStatus(true);
        product.setStock(req.getStock());
        product.setPrice(req.getPrice());

        return product;
    }

    public static ProductRequest toRequest(
        Product product
    ) {
        ProductRequest request = new ProductRequest();
        request.setName(product.getName());
        request.setDescription(product.getDescription());
        request.setStatus(product.getStatus());
        request.setStock(product.getStock());
        request.setPrice(product.getPrice());

        return request;
    }

    public static ProductResponse toResponse(
        Product product
    ) {
        NumberFormat indo = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setStock(product.getStock());
        response.setPrice(indo.format(product.getPrice()));
        response.setStatus(product.getStatus() ? 
            "Aktif" : "Tidak Aktif");

        return response;
    }
}
