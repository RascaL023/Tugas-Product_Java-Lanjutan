package com.waras.sales_service.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SaleRequest {
    @NotNull(message = "ID produk tidak boleh kosong")
    private Long productId;

    @NotNull(message = "Jumlah produk wajib diisi")
    @Min(value = 1, message = "Jumlah produk minimal 1")
    private Integer qty;
}
