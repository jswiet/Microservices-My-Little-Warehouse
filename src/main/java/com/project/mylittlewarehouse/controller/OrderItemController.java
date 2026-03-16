package com.project.mylittlewarehouse.controller;

import com.project.mylittlewarehouse.DTO.NewOrderItemRequestDTO;
import com.project.mylittlewarehouse.DTO.OrderItemDTO;
import com.project.mylittlewarehouse.service.OrderItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orderItem/")
public class OrderItemController {
    
    private final OrderItemService orderItemService;
    
    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
        
    }
    
    @PostMapping("create")
    public String createNewOrderItem() {
        return orderItemService.createNewOrderItem();
    }
    
    @PatchMapping("{orderItemId}/addProduct")
    public OrderItemDTO addProductAndQuantityAndPriceAtTime(@PathVariable("orderItemId") String orderItemId,
                                                            @RequestBody
                                                            List<NewOrderItemRequestDTO> newOrderItemRequestDTO) {
        return orderItemService.addProductAndQuantityAndPriceAtTime(orderItemId, newOrderItemRequestDTO);
    }
}
