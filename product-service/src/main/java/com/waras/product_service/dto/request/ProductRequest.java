package com.waras.product_service.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProductRequest {
    @NotBlank(message = "Nama tidak boleh kosong")
    @Size(max = 30, message = "Nama terlalu panjang")
    private String name;

    @Size(max = 130, message = "Deskripsi terlalu panjang")
    private String description;
    
    @NotNull(message = "Stok tidak boleh kosong")
    @Min(value = 0, message = "Stok minimal 0")
    private Integer stock;

    @NotNull(message = "Harga tidak boleh kosong")
    @Min(value = 5000, message = "Harga minimal Rp.5000")
    private Integer price;

    @NotNull
    private Boolean status;
}
