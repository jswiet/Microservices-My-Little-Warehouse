package com.project.mylittlewarehouse.entity;

import java.math.BigDecimal;

public class OrderedProducts {
    
    private Long productId;
    private Integer quantity;
    private BigDecimal priceAtTime;
    
    public OrderedProducts(Long productId, int quantity, BigDecimal priceAtTime) {
        this.productId = productId;
        this.quantity = quantity;
        this.priceAtTime = priceAtTime;
    }
    public OrderedProducts() {
    
    }
    
    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public BigDecimal getPriceAtTime() {
        return priceAtTime;
    }
    public void setPriceAtTime(BigDecimal priceAtTime) {
        this.priceAtTime = priceAtTime;
    }
}
