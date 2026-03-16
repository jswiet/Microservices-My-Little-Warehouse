package com.project.mylittlewarehouse.repository;

import com.project.mylittlewarehouse.entity.Order;
import com.project.mylittlewarehouse.status.OrderStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findOrderByUserId(Long userId);
    Optional<Order> findOrderByUserIdAndOrderStatus(Long userId, OrderStatus orderStatus);
    
    @Modifying
    @Transactional
    @Query("UPDATE Order o SET o.totalOrderAmount=?2 WHERE o.id=?1")
    int updateTotalAmount(Long id, BigDecimal updatedAmount);
    
    @Modifying
    @Transactional
    @Query("UPDATE Order o SET o.orderStatus=?2 WHERE o.id=?1")
    int updateOrderStatus(Long orderId, OrderStatus orderStatus);

}
