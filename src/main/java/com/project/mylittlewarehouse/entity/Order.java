package com.project.mylittlewarehouse.entity;

import com.project.mylittlewarehouse.status.OrderStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity
@Table(name = "orders")
public class Order {
    
    @Id
    @SequenceGenerator(
            name = "order_sequence",
            sequenceName = "order_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "order_sequence"
    )
    private Long id;
    
    private Long userId;
    
    private String orderItemId;
    
    @Column(
            name = "totalAmount",
            nullable = false,
            scale = 2)
    private BigDecimal totalOrderAmount;
    
    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;
    
    public Order() {
    }
    public Order(Long id, Long userId, String orderItemId, BigDecimal totalOrderAmount, OrderStatus orderStatus) {
        this.id = id;
        this.userId = userId;
        this.orderItemId = orderItemId;
        this.totalOrderAmount = totalOrderAmount;
        this.orderStatus = orderStatus;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getOrderItemId() {
        return orderItemId;
    }
    public void setOrderItemId(String orderItemId) {
        this.orderItemId = orderItemId;
    }
    public BigDecimal getTotalOrderAmount() {
        return totalOrderAmount;
    }
    public void setTotalOrderAmount(BigDecimal totalOrderAmount) {
        this.totalOrderAmount = totalOrderAmount;
    }
    public OrderStatus getOrderStatus() {
        return orderStatus;
    }
    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id) && Objects.equals(userId,
                order.userId) && Objects.equals(totalOrderAmount,
                order.totalOrderAmount) && orderStatus == order.orderStatus;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, userId, totalOrderAmount, orderStatus);
    }
    @Override
    public String toString() {
        return null;
    }
    
}
