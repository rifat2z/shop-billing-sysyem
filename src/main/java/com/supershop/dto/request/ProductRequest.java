package com.supershop.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {
    @NotBlank
    private String name;

    private String description;

    @NotBlank
    private String barcode;

    @NotNull
    private BigDecimal unitPrice;

    @NotNull
    private BigDecimal sellingPrice;

    private Integer stockQuantity;
    private Integer minStockLevel;

    private BigDecimal vatRate;
    private BigDecimal discountRate;
}
