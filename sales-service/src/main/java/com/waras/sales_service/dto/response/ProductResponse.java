package com.waras.sales_service.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProductResponse {
    private Long id;
    private String name;
    private String status;
    private String price;
    private Integer stock;
}
