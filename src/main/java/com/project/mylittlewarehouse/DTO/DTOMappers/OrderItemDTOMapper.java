package com.project.mylittlewarehouse.DTO.DTOMappers;

import com.project.mylittlewarehouse.DTO.OrderItemDTO;
import com.project.mylittlewarehouse.entity.OrderItem;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class OrderItemDTOMapper implements Function<OrderItem, OrderItemDTO> {
    
    @Override
    public OrderItemDTO apply(OrderItem orderItem) {
        return new OrderItemDTO(
                orderItem.getId(),
                orderItem.getOrderedProducts()
        );
    }
}
