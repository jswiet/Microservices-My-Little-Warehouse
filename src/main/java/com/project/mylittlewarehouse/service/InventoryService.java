package com.project.mylittlewarehouse.service;

import com.project.mylittlewarehouse.DTO.DTOMappers.InventoryDTOMapper;
import com.project.mylittlewarehouse.DTO.InventoryDTO;
import com.project.mylittlewarehouse.DTO.NewInventoryRequestDTO;
import com.project.mylittlewarehouse.entity.Inventory;
import com.project.mylittlewarehouse.entity.Product;
import com.project.mylittlewarehouse.exception.ResourceNotFound;
import com.project.mylittlewarehouse.repository.InventoryRepository;
import com.project.mylittlewarehouse.repository.ProductRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final InventoryDTOMapper inventoryDTOMapper;
    private final ProductRepository productRepository;
    
    public InventoryService(InventoryRepository inventoryRepository, InventoryDTOMapper inventoryDTOMapper, ProductRepository productRepository) {
        this.inventoryRepository = inventoryRepository;
        this.inventoryDTOMapper = inventoryDTOMapper;
        this.productRepository = productRepository;
    }
    public List<InventoryDTO> getAllInventory() {
        return inventoryRepository.findAll()
                                  .stream()
                                  .filter(i -> i.getProduct() != null)
                                  .map(inventoryDTOMapper)
                                  .collect(Collectors.toList());
    }
    
    public InventoryDTO getInventoryById(Long id) {
        return inventoryRepository.findById(id).map(inventoryDTOMapper).orElseThrow(() -> new ResourceNotFound(
                "Inventory with id: " + id + " not found"));
    }
    
    public int getStockByProductId(Long productId){
        return inventoryRepository.findStockQuantityById(productId)
                .map(Inventory::getStockQuantity)
                .orElseThrow(()-> new ResourceNotFound("Product not found"));
    }
    
    public InventoryDTO addNewInventory(NewInventoryRequestDTO newInventoryRequestDTO) {
        Product product = productRepository.findById(newInventoryRequestDTO.productId())
                                           .orElseThrow(() -> new ResourceNotFound("Product not found"));
        Inventory inventory = new Inventory(product, newInventoryRequestDTO.stockQuantity());
        Inventory savedInventory = inventoryRepository.save(inventory);
        return inventoryDTOMapper.apply(savedInventory);
    }
    
    public void deleteInventoryById(Long id) {
        boolean exist = inventoryRepository.existsById(id);
        if (!exist) {
            throw new ResourceNotFound("Inventory with id: " + id + " not " + "found");
        }
        inventoryRepository.deleteById(id);
    }
    
    public int updateStockQty(Long id, int updatedStockQty) throws BadRequestException {
        Inventory inventory = inventoryRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Inventory not " +
                "found"));
        if (inventory.getProduct() == null) {
            throw new ResourceNotFound("Product doesn't exist yet");
        }
        if (updatedStockQty < 0) {
            throw new BadRequestException("Stock quantity can't be negative");
        }
        return inventoryRepository.updateStock(id, updatedStockQty);
    }
    
    public void updateLastUpdated(Long id) {
        Inventory inventory = inventoryRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Inventory not " +
                "found"));
        inventory.setLastUpdated(LocalDateTime.now());
        inventoryRepository.save(inventory);
    }
}
