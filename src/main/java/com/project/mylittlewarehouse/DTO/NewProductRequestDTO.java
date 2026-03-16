package com.project.mylittlewarehouse.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record NewProductRequestDTO(
        @NotBlank
        @Size(min = 1, max = 50, message = "Name must be between 1 and 50 characters")
        String name,
        
        @NotBlank
        @Size(min =1, max = 500, message = "Description must be between 1 and 500 characters")
        String description,
        
        @NotNull
        @DecimalMin(value = "0.01", message = "Price must be greater than 0.01")
        BigDecimal price
) {
}
