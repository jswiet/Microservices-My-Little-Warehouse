package com.project.mylittlewarehouse.DTO.DTOMappers;

import com.project.mylittlewarehouse.DTO.OrderedProductsDTO;
import com.project.mylittlewarehouse.entity.OrderedProducts;

import java.util.function.Function;

public class OrderedProductsDTOMapper implements Function<OrderedProducts, OrderedProductsDTO> {
    
    @Override
    public OrderedProductsDTO apply(OrderedProducts orderedProducts) {
        return new OrderedProductsDTO(
                orderedProducts.getProductId(),
                orderedProducts.getQuantity(),
                orderedProducts.getPriceAtTime()
        );
    }
}
