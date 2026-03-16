package com.project.mylittlewarehouse.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "orderItem")
public class OrderItem {
    
    @Id
    private String id;
    
    private Long userId;
    private List<OrderedProducts> orderedProducts = new ArrayList<>();
    private BigDecimal orderTotal;
    
    public OrderItem() {
    }
    
    public OrderItem(Long userId, List<OrderedProducts> orderedProducts, BigDecimal orderTotal) {
        this.userId = userId;
        this.orderedProducts = orderedProducts;
        this.orderTotal = orderTotal;
    }
    
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public List<OrderedProducts> getOrderedProducts() {
        return orderedProducts;
    }
    public void setOrderedProducts(List<OrderedProducts> orderedProducts) {
        this.orderedProducts = orderedProducts;
    }
    
    public BigDecimal getOrderTotal() {
        return orderTotal;
    }
    public void setOrderTotal(BigDecimal orderTotal) {
        this.orderTotal = orderTotal;
    }
}