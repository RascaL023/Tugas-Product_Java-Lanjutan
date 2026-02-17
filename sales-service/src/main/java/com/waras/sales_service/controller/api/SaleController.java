package com.waras.sales_service.controller.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.waras.sales_service.dto.response.ProductClientResponse;

@RestController
@RequestMapping("/api/sales")
public class SaleController {
    private final WebClient webClient = WebClient.builder()
        .baseUrl("http://localhost:8080/api").build();

    @GetMapping("/getProduct")
    public ResponseEntity<?> getProductById(
        @RequestParam("id") Long id
    ) {
        try {
            ProductClientResponse res = webClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .bodyToMono(ProductClientResponse.class)
                .block();

            return new ResponseEntity<>
                (res, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
            System.out.println("Reasson" + e.getCause());

            if (e.getCause() != null && e.getCause().toString().contains("Connection refused")) {
                return new ResponseEntity<>("Koneksi ke service gagal", HttpStatus.SERVICE_UNAVAILABLE);
            }
            
            return new ResponseEntity<>("Gagal karena hal lain", HttpStatus.NOT_FOUND);
        }
    }
}

