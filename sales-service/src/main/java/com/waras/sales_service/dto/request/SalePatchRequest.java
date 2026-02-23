package com.waras.sales_service.dto.request;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SalePatchRequest {
    @Min(value = 1, message = "ID minimal 1")
    private Long productId;

    @Min(value = 1, message = "Jumlah produk minimal 1")
    private Integer qty;
 
    private Boolean deleted;
}
