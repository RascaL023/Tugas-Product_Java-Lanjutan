package com.waras.product_service.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.waras.product_service.dto.request.ProductPatchRequest;
import com.waras.product_service.entity.Product;

@Service
public interface ProductService {
    Product upsert(Long id, Product product);
    Product getById(Long id);
    Page<Product> getAll(String name, Pageable pageable);
    void deleteById(Long id);
    Product patchUpdate(Long id, ProductPatchRequest req);
}
