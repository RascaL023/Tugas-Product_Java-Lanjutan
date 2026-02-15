package com.waras.product_service.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.waras.product_service.dto.mapper.ProductMapper;
import com.waras.product_service.dto.pagination.PageResponse;
import com.waras.product_service.dto.request.ProductPatchRequest;
import com.waras.product_service.dto.request.ProductRequest;
import com.waras.product_service.dto.response.ProductResponse;
import com.waras.product_service.entity.Product;
import com.waras.product_service.service.ProductService;
import com.waras.product_service.util.MessageUtil;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired ProductService productService;

    private final int defsize = 5;
    private ResponseEntity<ProductResponse> upsertWrapper(
        Long id, ProductRequest request
    ) {
        return ResponseEntity.ok(
            ProductMapper.toResponse(
                productService.upsert(
                    id, ProductMapper.toEntity(request)
                )
            )
        );
    }

    private ResponseEntity<ProductResponse> 
        okResponseWrapper(Product product) {
        return ResponseEntity.ok(
            ProductMapper.toResponse(product)
        );
    }


    @PostMapping // 201
    public ResponseEntity<ProductResponse> add(
        @Valid @RequestBody ProductRequest request
    ) {
        ProductResponse saved = ProductMapper.toResponse(
            productService.upsert(
                null, ProductMapper.toEntity(request)
            )
        );

        URI loc = URI.create("/api/products" + saved.getId());
        return ResponseEntity
            .created(loc)
            .body(saved);
    }


    @GetMapping("/{id}") // 200
    public ResponseEntity<ProductResponse> getById(
        @PathVariable("id") Long id
    ) {
        return okResponseWrapper(
            productService.getById(id)
        );
    }
    
    @GetMapping
    public ResponseEntity<PageResponse<ProductResponse>> getAll(
        @RequestParam(required = false) String name,
        @PageableDefault(size = defsize) Pageable pageable
    ) {
        return MessageUtil.successPaged(
            productService.getAll(name, pageable), 
            ProductMapper::toResponse
        );
    }

    
    @PatchMapping("/{id}") // 200
    public ResponseEntity<ProductResponse> patchUpdate(
        @PathVariable("id") Long id,
        @Valid @RequestBody ProductPatchRequest request
    ) {
        return okResponseWrapper(
            productService.patchUpdate(id, request)
        );
    }


    @PutMapping("/{id}") // 200
    public ResponseEntity<ProductResponse> updateAll(
        @PathVariable("id") Long id,
        @Valid @RequestBody ProductRequest request
    ) {
        return upsertWrapper(id, request);
    }
    

    @DeleteMapping("/{id}") // 204
    public ResponseEntity<Void> delete(
        @PathVariable Long id
    ) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
