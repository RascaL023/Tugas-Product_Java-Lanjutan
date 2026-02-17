package com.waras.sales_service.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProductClientResponse {
    private Long id;
    private String name;
    private String description;
    private String status;
    private String price;
    private Integer stock;
}

