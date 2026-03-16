package com.project.mylittlewarehouse.service;

import com.project.mylittlewarehouse.DTO.DTOMappers.PaymentDTOMapper;
import com.project.mylittlewarehouse.DTO.PaymentDTO;
import com.project.mylittlewarehouse.entity.Order;
import com.project.mylittlewarehouse.entity.OrderedProducts;
import com.project.mylittlewarehouse.entity.Payment;
import com.project.mylittlewarehouse.exception.ResourceNotFound;
import com.project.mylittlewarehouse.repository.OrderRepository;
import com.project.mylittlewarehouse.repository.PaymentRepository;
import com.project.mylittlewarehouse.status.PaymentStatus;
import jakarta.transaction.Transactional;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {
    
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final PaymentDTOMapper paymentDTOMapper;
    private final InventoryService inventoryService;
    private final OrderService orderService;
    
    public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository, PaymentDTOMapper paymentDTOMapper, InventoryService inventoryService, OrderService orderService) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
        this.paymentDTOMapper = paymentDTOMapper;
        this.inventoryService = inventoryService;
        this.orderService = orderService;
    }
    public PaymentDTO createNewPayment(Long orderId) {
        Order order = orderRepository.findById(orderId)
                                     .orElseThrow(
                                             () -> new ResourceNotFound("Order with id: " + orderId + " not found"));
        Payment payment = new Payment(orderId, order.getTotalOrderAmount(), PaymentStatus.PENDING);
        Payment savedPayment = paymentRepository.save(payment);
        return paymentDTOMapper.apply(savedPayment);
    }
    
    @Transactional
    public void updatePaymentStatus(Long paymentId) throws BadRequestException {
        Payment payment = paymentRepository.findById(paymentId)
                                           .orElseThrow(() -> new ResourceNotFound(
                                                   "Payment with id: " + paymentId + " not found"));
        payment.setPaymentStatus(PaymentStatus.PAID);
        Long order = payment.getOrderId();
        List<OrderedProducts> orderedProductsList = orderService.getOrderedProductsByOrderId(order);
        
        for (OrderedProducts o : orderedProductsList) {
            int oldQuantity = inventoryService.getStockByProductId(o.getProductId());
            int newQuantity = oldQuantity - o.getQuantity();
            inventoryService.updateStockQty(o.getProductId(), newQuantity);
        }
    }
}
