package com.waras.product_service.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.waras.product_service.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByNameContainingIgnoreCaseAndStatusTrue(String name, Pageable pageable);
    Page<Product> findAllByStatusTrue(Pageable pageable);
    Page<Product> findAllByStatusFalse(Pageable pageable);
    Optional<Product> findByIdAndStatusTrue(Long id);
}
