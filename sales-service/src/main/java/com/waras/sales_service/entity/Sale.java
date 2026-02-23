package com.waras.sales_service.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "sales")
@Getter @Setter
public class Sale {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, name = "date")
    private LocalDateTime date;
    @Column(nullable = false, name = "product_id")
    private Long productId;
    @Column(nullable = false, name = "qty")
    private Integer qty;
    @Column(name = "total")
    private Long total;
    @Column(name = "deleted")
    private Boolean deleted;
}
