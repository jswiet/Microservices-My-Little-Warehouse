package com.project.mylittlewarehouse.DTO.DTOMappers;

import com.project.mylittlewarehouse.DTO.ProductDTO;
import com.project.mylittlewarehouse.entity.Product;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class ProductDTOMapper implements Function<Product, ProductDTO> {
    
    @Override
    public ProductDTO apply(Product product) {
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice()
        );
    }
}
