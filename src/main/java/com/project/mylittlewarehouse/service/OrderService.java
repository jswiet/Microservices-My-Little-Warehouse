package com.project.mylittlewarehouse.service;

import com.project.mylittlewarehouse.DTO.DTOMappers.OrderDTOMapper;
import com.project.mylittlewarehouse.DTO.NewOrderRequestDTO;
import com.project.mylittlewarehouse.DTO.OrderDTO;
import com.project.mylittlewarehouse.entity.Order;
import com.project.mylittlewarehouse.entity.OrderItem;
import com.project.mylittlewarehouse.entity.OrderedProducts;
import com.project.mylittlewarehouse.exception.ResourceNotFound;
import com.project.mylittlewarehouse.repository.OrderItemRepository;
import com.project.mylittlewarehouse.repository.OrderRepository;
import com.project.mylittlewarehouse.status.OrderStatus;
import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    
    private final UserServiceClient userServiceClient;
    private final OrderRepository orderRepository;
    private final OrderDTOMapper orderDTOMapper;
    private final OrderItemRepository orderItemRepository;
    
    public OrderService(OrderRepository orderRepository, OrderDTOMapper orderDTOMapper, UserServiceClient userServiceClient, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderDTOMapper = orderDTOMapper;
        this.userServiceClient = userServiceClient;
        this.orderItemRepository = orderItemRepository;
        
    }
    
    public OrderDTO createOrder(@Valid NewOrderRequestDTO newOrderRequestDTO) {
        if (userServiceClient.getUserById(newOrderRequestDTO.userId()) == null) {
            throw new ResourceNotFound("User with id: " + newOrderRequestDTO.userId() + " not found");
        }
        Order order = new Order();
        order.setUserId(newOrderRequestDTO.userId());
        order.setTotalOrderAmount(newOrderRequestDTO.totalAmount());
        order.setOrderStatus(OrderStatus.CREATED);
        order.setOrderItemId(newOrderRequestDTO.orderItemId());
        Order savedOrder = orderRepository.save(order);
        return orderDTOMapper.apply(savedOrder);
    }
    
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                              .map(orderDTOMapper)
                              .collect(Collectors.toList());
    }
    
    public OrderDTO getOrderById(Long id) {
        return orderRepository.findById(id)
                              .map(orderDTOMapper)
                              .orElseThrow(() -> new ResourceNotFound(
                                      "Order with id: " + id + " not found"));
    }
    
    public OrderDTO getOrderByUserId(Long userId) {
        return orderRepository.findOrderByUserId(userId)
                              .map(orderDTOMapper)
                              .orElseThrow(() -> new ResourceNotFound(
                                      "Order with user id: " + userId + " not found"));
    }
    
    public OrderDTO getOrderByStatus(Long userId, OrderStatus orderStatus) {
        return orderRepository.findOrderByUserIdAndOrderStatus(userId, orderStatus)
                              .map(orderDTOMapper)
                              .orElseThrow(() -> new ResourceNotFound(
                                      "Order with status: " + orderStatus + " or with user id: " + userId + " not found")
                              );
    }
    public List<OrderedProducts> getOrderedProductsByOrderId(Long orderId) {
        String orderItemId = orderRepository.findById(orderId)
                                          .map(Order::getOrderItemId)
                                          .orElseThrow(() -> new ResourceNotFound(
                                                  "Order with id: " + orderId + " not found"));

        return orderItemRepository.findById(orderItemId)
                                  .map(OrderItem::getOrderedProducts)
                                  .orElseThrow(() -> new ResourceNotFound(
                                          "OrderItem with id: " + orderItemId + " not found"));
    }
    
    public OrderDTO updateTotalAmount(Long orderId, BigDecimal newAmount) throws BadRequestException {
        int changedRows = orderRepository.updateTotalAmount(orderId, newAmount);
        if (changedRows == 0) {
            throw new ResourceNotFound("Order not found");
        }
        Order order = orderRepository.findById(orderId)
                                     .orElseThrow(() -> new ResourceNotFound("Order not found"));
        
        return orderDTOMapper.apply(order);
    }
    
    public OrderDTO updateOrderStatus(Long orderId, OrderStatus updatedOrderStatus) {
        int changedRows = orderRepository.updateOrderStatus(orderId, updatedOrderStatus);
        if (changedRows == 0) {
            throw new ResourceNotFound("Order not found");
        }
        Order order = orderRepository.findById(orderId)
                                     .orElseThrow(() -> new ResourceNotFound("Order not found"));
        return orderDTOMapper.apply(order);
    }
    public void deleteOrder(Long orderId) {
        orderRepository.deleteById(orderId);
    }
}
