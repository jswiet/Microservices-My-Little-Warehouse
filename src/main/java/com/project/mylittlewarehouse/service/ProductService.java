package com.project.mylittlewarehouse.service;

import com.project.mylittlewarehouse.DTO.DTOMappers.ProductDTOMapper;
import com.project.mylittlewarehouse.DTO.NewProductRequestDTO;
import com.project.mylittlewarehouse.DTO.ProductDTO;
import com.project.mylittlewarehouse.entity.Product;
import com.project.mylittlewarehouse.exception.ResourceAlreadyExists;
import com.project.mylittlewarehouse.exception.ResourceNotFound;
import com.project.mylittlewarehouse.repository.ProductRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductDTOMapper productDTOMapper;
    
    public ProductService(ProductRepository productRepository, ProductDTOMapper productDTOMapper) {
        this.productRepository = productRepository;
        this.productDTOMapper = productDTOMapper;
    }
    
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream().map(productDTOMapper).collect(Collectors.toList());
    }
    
    public ProductDTO getProductById(Long id) {
        return productRepository.findById(id)
                                .map(productDTOMapper)
                                .orElseThrow(() -> new ResourceNotFound("Product with id: " + id + " not found"));
    }
    
    public BigDecimal getPriceByProductId(Long id) {
        return productRepository.findById(id)
                .map(Product::getPrice)
                .orElseThrow(()->new ResourceNotFound("Product with id: " + id + " not found"));
    }
    
    public ProductDTO addProduct(NewProductRequestDTO productDTO) {
        if(productRepository.existsByNameAndDescriptionAndPrice(productDTO.name(), productDTO.description(),
                productDTO.price())){
            throw new ResourceAlreadyExists("This product already exists");
        }
        Product product = new Product(productDTO.name(), productDTO.description(), productDTO.price());
        Product savedProduct = productRepository.save(product);
        return productDTOMapper.apply(savedProduct);
    }
    
    public void deleteProductById(Long id) {
        boolean exist = productRepository.existsById(id);
        if (!exist) {
            throw new ResourceNotFound("Product with id: " + id + " not " + "found");
        }
        productRepository.deleteById(id);
    }
    
    public int updateProductName(Long id, String updatedName) throws BadRequestException {
        if (updatedName == null || updatedName.isBlank() || updatedName.length() > 50) {
            throw new BadRequestException("Name cannot be blank, and must be between 1 and 50 characters");
        }
        int updatedRows = productRepository.updateProductName(id, updatedName);
        if (updatedRows == 0) {
            throw new ResourceNotFound("Product with id: " + id + " not " + "found");
        }
        return updatedRows;
    }
    public int updateProductDescription(Long id, String updatedDescription) throws BadRequestException {
        if (updatedDescription == null || updatedDescription.isBlank() || updatedDescription.length() > 500) {
            throw new BadRequestException("Description cannot be blank, and must be between 1 and 500 characters");
        }
        int updatedRows = productRepository.updateProductDescription(id, updatedDescription);
        if (updatedRows == 0) {
            throw new ResourceNotFound("Product with id: " + id + " not " + "found");
        }
        return updatedRows;
    }
    public int updateProductPrice(Long id, BigDecimal updatedPrice) throws BadRequestException {
        if (updatedPrice == null || updatedPrice.compareTo(new BigDecimal("0.01")) < 0) {
            throw new BadRequestException("Price cannot be blank, and must be greater than 0.01");
        }
        int updatedRows = productRepository.updateProductPrice(id, updatedPrice);
        if (updatedRows == 0) {
            throw new ResourceNotFound("Product with id: " + id + " not " + "found");
        }
        return updatedRows;
    }
  
}
