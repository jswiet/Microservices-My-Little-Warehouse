package com.project.mylittlewarehouse.DTO.DTOMappers;

import com.project.mylittlewarehouse.DTO.PaymentDTO;
import com.project.mylittlewarehouse.entity.Payment;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class PaymentDTOMapper implements Function<Payment, PaymentDTO> {
    
    @Override
    public PaymentDTO apply(Payment payment) {
        return new PaymentDTO(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getPaymentStatus()
        );
    }
}
