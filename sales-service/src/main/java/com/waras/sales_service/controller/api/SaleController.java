package com.waras.sales_service.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.waras.sales_service.dto.request.SalePatchRequest;
import com.waras.sales_service.dto.request.SaleRequest;
import com.waras.sales_service.service.impl.SaleServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sales")
public class SaleController {
    @Autowired SaleServiceImpl saleServiceImpl;


    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
        @PathVariable("id") Long id
    ) {
        return ResponseEntity.ok(
            saleServiceImpl.getById(id)
        );
    }


    @PostMapping
    public ResponseEntity<?> add(
        @Valid @RequestBody SaleRequest request
    ) {
        return ResponseEntity.ok(
            saleServiceImpl.add(request)
        );
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
        @PathVariable("id") Long id
    ) {
        saleServiceImpl.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    @PatchMapping("/{id}")
    public ResponseEntity<?> patchUpdate(
        @PathVariable("id") Long id,
        @RequestBody SalePatchRequest request
    ) {
        return ResponseEntity.ok(
            saleServiceImpl.patchUpdate(id, request)
        );
    }
}

