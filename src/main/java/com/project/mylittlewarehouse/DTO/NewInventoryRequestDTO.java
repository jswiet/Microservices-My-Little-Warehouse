package com.project.mylittlewarehouse.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record NewInventoryRequestDTO(
        @NotNull
        Long productId,
        
        @NotNull
        @Min(
                value = 0,
                message = "Stock can't be negative")
        int stockQuantity
) {
}
