package com.waras.sales_service.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SaleResponse {
    private Long id;
    private LocalDateTime date;
    private Map<Long, String> products;
    private Integer qty;
    private Integer remainingStock;
    private Long total;
}
