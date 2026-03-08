package com.waras.product_service.service;

import java.util.List;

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
    List<Product> getAll();
    void deleteById(Long id);
    Product patchUpdate(Long id, ProductPatchRequest req);
}
