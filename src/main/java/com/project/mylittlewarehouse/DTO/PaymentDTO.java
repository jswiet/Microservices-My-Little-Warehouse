package com.project.mylittlewarehouse.DTO;

import com.project.mylittlewarehouse.status.PaymentStatus;

import java.math.BigDecimal;

public record PaymentDTO(
        Long id,
        Long orderId,
        BigDecimal amount,
        PaymentStatus paymentStatus
) {
}
