package com.project.mylittlewarehouse.DTO;

import com.project.mylittlewarehouse.status.PaymentStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record NewPaymentRequestDTO(
        
        @NotNull
        Long orderId,
        @NotNull
        @DecimalMin(
                value = "0.01",
                message = "Amount must be greater than 0.01")
        BigDecimal amount,
        @NotNull
        @Enumerated(EnumType.STRING)
        PaymentStatus paymentStatus
) {
}
