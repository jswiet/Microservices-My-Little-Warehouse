package com.project.mylittlewarehouse.controller;

import com.project.mylittlewarehouse.DTO.PaymentDTO;
import com.project.mylittlewarehouse.service.PaymentService;
import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payment/")
public class PaymentController {
    
    private final PaymentService paymentService;
    
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    
    @PostMapping("order/{orderId}")
    public PaymentDTO createNewPayment(@PathVariable("orderId") Long orderId) {
        return paymentService.createNewPayment(orderId);
    }
    
    @PatchMapping("update/{paymentId}")
    public void updatePaymentStatus(@PathVariable("paymentId") Long paymentId) throws BadRequestException {
        paymentService.updatePaymentStatus(paymentId);
    }
}
