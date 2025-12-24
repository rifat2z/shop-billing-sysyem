package com.supershop.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private String barcode;
    private BigDecimal unitPrice;
    private BigDecimal sellingPrice;
    private Integer stockQuantity;
    private Integer minStockLevel;
    private BigDecimal vatRate;
    private BigDecimal discountRate;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
