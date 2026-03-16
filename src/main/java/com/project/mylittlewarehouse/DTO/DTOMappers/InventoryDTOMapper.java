package com.project.mylittlewarehouse.DTO.DTOMappers;

import com.project.mylittlewarehouse.DTO.InventoryDTO;
import com.project.mylittlewarehouse.DTO.ProductDTO;
import com.project.mylittlewarehouse.entity.Inventory;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class InventoryDTOMapper implements Function<Inventory, InventoryDTO> {
    
    @Override
    public InventoryDTO apply(Inventory inventory) {
        return new InventoryDTO(
                inventory.getId(),
                new ProductDTO(
                        inventory.getProduct().getId(),
                        inventory.getProduct().getName(),
                        inventory.getProduct().getDescription(),
                        inventory.getProduct().getPrice()
                ),
                inventory.getStockQuantity(),
                inventory.getLastUpdated()
        );
    }
    
}
