package com.waras.product_service.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.waras.product_service.dto.request.ProductPatchRequest;
import com.waras.product_service.entity.Product;
import com.waras.product_service.exception.ProductNotFoundException;
import com.waras.product_service.repository.ProductRepository;
import com.waras.product_service.service.ProductService;


@Service
public class ProductServiceImpl implements ProductService {
    @Autowired ProductRepository productRepository;

    public Product upsert(Long id, Product pr) {
        if (id == null) 
            return productRepository.save(pr);
        
        Product product = getById(id);
        product.setName(pr.getName());
        product.setDescription(pr.getDescription());
        product.setPrice(pr.getPrice());
        product.setStock(pr.getStock());

        return productRepository.save(product);
    }

    public Product getById(Long id) {
        return productRepository.findByIdAndStatusTrue(id)
            .orElseThrow(() -> new ProductNotFoundException(
                "Produk dengan id " +id+ " tidak ditemukkan"
        ));
    }

    public Product getByIdIgnoreStatus(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException(
                "Produk dengan id " +id+ " tidak ditemukkan"
        ));
    }


    public Page<Product> getAll(String name, Pageable paged) {
        if (name == null || name.isBlank())
            return productRepository.findAllByStatusTrue(paged);

        return productRepository.
            findByNameContainingIgnoreCaseAndStatusTrue(
                name, paged
        );
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public void deleteById(Long id) {
        Product product = getById(id);
        product.setStatus(false);
        productRepository.save(product);
    }

    public Product patchUpdate(
        Long id, ProductPatchRequest req
    ) {
        Product product = getByIdIgnoreStatus(id);
        if (req.getName() != null) 
            product.setName(req.getName());
        if (req.getDescription() != null) 
            product.setDescription(req.getDescription());
        if (req.getStock() != null) 
            product.setStock(req.getStock());
        if (req.getPrice() != null) 
            product.setPrice(req.getPrice());
        if (req.getStatus() != null) 
            product.setStatus(req.getStatus());
        
        if (product.getStock() == 0) product.setStatus(false);
        
        return productRepository.save(product);
    }
}
