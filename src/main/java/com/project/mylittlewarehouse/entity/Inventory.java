package com.project.mylittlewarehouse.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.Objects;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "inventory")
public class Inventory {
    @Id
    @SequenceGenerator(
            name = "inventory_sequence",
            sequenceName = "inventory_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "inventory_sequence"
    )
    private Long id;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productId")
    private Product product;
    
    @Min(0)
    @Column(
            name = "stockQuantity",
            nullable = false)
    private int stockQuantity;
    
    @LastModifiedDate
    private LocalDateTime lastUpdated;
    
    public Inventory(Product product, int stockQuantity
    ) {
        this.product = product;
        this.stockQuantity = stockQuantity;
    }
    public Inventory() {
    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public int getStockQuantity() {
        return stockQuantity;
    }
    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }
    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Inventory inventory = (Inventory) o;
        return id == inventory.id && stockQuantity == inventory.stockQuantity && Objects.equals(
                lastUpdated, inventory.lastUpdated);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, stockQuantity, lastUpdated);
    }
    @Override
    public String toString() {
        return "Inventory{" +
                "id=" + id +
                ", stockQuantity=" + stockQuantity +
                ", lastUpdated=" + lastUpdated +
                '}';
    }
    public Product getProduct() {
        return product;
    }
    public void setProduct(Product product) {
        this.product = product;
    }
}
