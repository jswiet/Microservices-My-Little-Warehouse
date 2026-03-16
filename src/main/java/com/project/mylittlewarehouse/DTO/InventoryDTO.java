package com.project.mylittlewarehouse.DTO;

import java.time.LocalDateTime;

public record InventoryDTO(
        Long id,
        ProductDTO product,
        int stockQuantity,
        LocalDateTime lastUpdated
) {
}
