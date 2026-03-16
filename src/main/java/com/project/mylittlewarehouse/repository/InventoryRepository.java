package com.project.mylittlewarehouse.repository;

import com.project.mylittlewarehouse.entity.Inventory;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    
    Optional<Inventory> findStockQuantityById(Long id);
    
    @Modifying
    @Transactional
    @Query("UPDATE Inventory i SET i.lastUpdated=CURRENT_TIMESTAMP, i.stockQuantity=?2 WHERE i.id=?1")
    int updateStock(Long id, int updatedStockQty);
}
