package com.project.mylittlewarehouse.repository;

import com.project.mylittlewarehouse.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    boolean existsByNameAndDescriptionAndPrice(String name, String description, BigDecimal price);
    
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.name =?2 WHERE p.id = ?1")
    int updateProductName(Long id, String updatedName);
    
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.description=?2 WHERE p.id=?1")
    int updateProductDescription(Long id, String updatedDescription);
    
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.price=?2 WHERE p.id=?1")
    int updateProductPrice(Long id, BigDecimal updatedPrice);
    
}
