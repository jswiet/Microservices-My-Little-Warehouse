package com.project.mylittlewarehouse.service;

import com.project.mylittlewarehouse.DTO.DTOMappers.OrderItemDTOMapper;
import com.project.mylittlewarehouse.DTO.NewOrderItemRequestDTO;
import com.project.mylittlewarehouse.DTO.OrderItemDTO;
import com.project.mylittlewarehouse.entity.OrderItem;
import com.project.mylittlewarehouse.entity.OrderedProducts;
import com.project.mylittlewarehouse.exception.ResourceNotFound;
import com.project.mylittlewarehouse.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderItemService {
    private final OrderItemRepository orderItemRepository;
    private final OrderItemDTOMapper orderItemDTOMapper;
    private final ProductService productService;
    
    public OrderItemService(OrderItemRepository orderItemRepository, OrderItemDTOMapper orderItemDTOMapper, ProductService productService) {
        this.orderItemRepository = orderItemRepository;
        this.orderItemDTOMapper = orderItemDTOMapper;
        this.productService = productService;
        
    }
    
    public String createNewOrderItem() {
        OrderItem orderItem = new OrderItem();
        OrderItem savedOrderItem = orderItemRepository.save(orderItem);
        orderItemDTOMapper.apply(savedOrderItem);
        
        return savedOrderItem.getId();
    }
    
    public OrderItemDTO addProductAndQuantityAndPriceAtTime(String orderItemId,
                                                            List<NewOrderItemRequestDTO> newOrderItemRequestDTO) {
        OrderItem orderItem = orderItemRepository.findById(orderItemId)
                                                 .orElseThrow(() -> new ResourceNotFound(
                                                         "OrderItem with id: " + orderItemId + " not found"));
        for (NewOrderItemRequestDTO dto : newOrderItemRequestDTO) {
            
            BigDecimal priceAtTime = productService.getPriceByProductId(dto.productId());
            
            OrderedProducts ordered = new OrderedProducts(
                    dto.productId(),
                    dto.quantity(),
                    priceAtTime
            );
            
            orderItem.getOrderedProducts().add(ordered);
            
        }
        OrderItem savedOrderItem = orderItemRepository.save(orderItem);
        return orderItemDTOMapper.apply(savedOrderItem);
    }
}
