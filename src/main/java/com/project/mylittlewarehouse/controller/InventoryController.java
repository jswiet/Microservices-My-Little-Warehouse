package com.project.mylittlewarehouse.controller;

import com.project.mylittlewarehouse.DTO.InventoryDTO;
import com.project.mylittlewarehouse.DTO.NewInventoryRequestDTO;
import com.project.mylittlewarehouse.service.InventoryService;
import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory/")
public class InventoryController {
    
    private final InventoryService inventoryService;
    
    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }
    
    @GetMapping
    public List<InventoryDTO> getAllInventory() {
        return inventoryService.getAllInventory();
    }
    
    @GetMapping("{id}")
    public InventoryDTO getInventoryById(@PathVariable("id") Long id) {
        return inventoryService.getInventoryById(id);
    }
    
    @GetMapping("product/{productId}")
    public int getStockByProductId(@PathVariable("productId") Long productId) {
        return inventoryService.getStockByProductId(productId);
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InventoryDTO addNewInventory(@RequestBody @Valid NewInventoryRequestDTO newInventoryRequestDTO) {
        return inventoryService.addNewInventory(newInventoryRequestDTO);
    }
    
    @DeleteMapping("{id}")
    public void deleteInventoryById(@PathVariable("id") Long id) {
        inventoryService.deleteInventoryById(id);
    }
    
    @PatchMapping("{id}/stock")
    public int updateStock(@PathVariable("id") Long id, @RequestBody int updatedStock) throws BadRequestException {
        return inventoryService.updateStockQty(id, updatedStock);
    }
    
    @PatchMapping("{id}/time")
    public void updateLastUpdatedToNow(@PathVariable("id") Long id) {
        inventoryService.updateLastUpdated(id);
    }
}
