package com.project.mylittlewarehouse.DTO;

import com.project.mylittlewarehouse.status.OrderStatus;

import java.math.BigDecimal;

public record OrderDTO(
        Long id,
        Long userId,
        String orderItemId,
        BigDecimal totalAmount,
        OrderStatus orderStatus
) {
}
