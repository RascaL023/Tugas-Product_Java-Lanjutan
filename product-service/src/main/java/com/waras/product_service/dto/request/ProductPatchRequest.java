package com.waras.product_service.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProductPatchRequest {
    @Size(max = 30, 
        message = "Nama terlalu panjang, maksimal 30 karakter")
    private String name;

    @Size(max = 130, 
        message = "Deskripsi terlau panjang, maksimal 130 karakter")
    private String description;

    @Min(value = 0, message = "Stok minimal 0")
    private Integer stock;

    @Min(value = 5000, message = "Harga minimal Rp. 5000")
    private Integer price;

    private Boolean status;
}
