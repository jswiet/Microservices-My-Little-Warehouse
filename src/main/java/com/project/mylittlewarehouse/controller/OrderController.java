package com.project.mylittlewarehouse.controller;

import com.project.mylittlewarehouse.DTO.NewOrderRequestDTO;
import com.project.mylittlewarehouse.DTO.OrderDTO;
import com.project.mylittlewarehouse.service.OrderService;
import com.project.mylittlewarehouse.status.OrderStatus;
import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders/")
public class OrderController {
    
    private final OrderService orderService;
    
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    
    @PostMapping("create")
    public OrderDTO createOrder(@RequestBody NewOrderRequestDTO newOrderRequestDTO) {
        return orderService.createOrder(newOrderRequestDTO);
    }
    
    @GetMapping
    public List<OrderDTO> getAllOrders() {
        return orderService.getAllOrders();
    }
    
    @GetMapping("{orderId}")
    public OrderDTO getOrderById(@PathVariable("orderId") Long orderId) {
        return orderService.getOrderById(orderId);
    }
    
    @GetMapping("user/{userId}")
    public OrderDTO getOrderByUserId(@PathVariable("userId") Long userId) {
        return orderService.getOrderByUserId(userId);
    }
    
    @GetMapping("user/{userId}/status/{status}")
    public OrderDTO getOrderByStatus(@PathVariable("userId") Long userId,
                                     @PathVariable("status") OrderStatus orderStatus) {
        return orderService.getOrderByStatus(userId, orderStatus);
    }
    
    @PatchMapping("{orderId}/amount")
    public OrderDTO changeTotalAmount(@PathVariable("orderId") Long orderId,
                                      @RequestBody BigDecimal newAmount) throws BadRequestException {
        return orderService.updateTotalAmount(orderId, newAmount);
    }
    
    @PatchMapping("{orderId}/status")
    public OrderDTO changeOrderStatus(@PathVariable("orderId") Long orderId,
                                      @RequestBody OrderStatus updatedOrderStatus) {
        return orderService.updateOrderStatus(orderId, updatedOrderStatus);
    }
    
    @DeleteMapping("{orderId}/delete")
    public void deleteOrder(@PathVariable("orderId") Long orderId) {
        orderService.deleteOrder(orderId);
    }
}
