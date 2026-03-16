package com.project.mylittlewarehouse.DTO.DTOMappers;

import com.project.mylittlewarehouse.DTO.OrderDTO;
import com.project.mylittlewarehouse.entity.Order;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class OrderDTOMapper implements Function<Order, OrderDTO> {
    
    @Override
    public OrderDTO apply(Order order) {
        return new OrderDTO(
                order.getId(),
                order.getUserId(),
                order.getOrderItemId(),
                order.getTotalOrderAmount(),
                order.getOrderStatus()
        );
    }
}
