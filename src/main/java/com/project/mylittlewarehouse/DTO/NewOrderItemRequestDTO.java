package com.project.mylittlewarehouse.DTO;

import jakarta.persistence.Column;

import java.math.BigDecimal;

public record NewOrderItemRequestDTO(
        Long productId,
        
        Integer quantity,
        
        @Column(scale = 2)
        BigDecimal priceAtTime
) {
}
