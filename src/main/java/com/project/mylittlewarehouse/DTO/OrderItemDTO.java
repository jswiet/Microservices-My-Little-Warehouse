package com.project.mylittlewarehouse.DTO;

import com.project.mylittlewarehouse.entity.OrderedProducts;

import java.util.List;

public record OrderItemDTO(
        String orderItemId,
        List<OrderedProducts> orderedProducts
) {
}
