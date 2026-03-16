package com.project.mylittlewarehouse.controller;

import com.project.mylittlewarehouse.DTO.NewProductRequestDTO;
import com.project.mylittlewarehouse.DTO.ProductDTO;
import com.project.mylittlewarehouse.service.ProductService;
import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products/")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProducts();
    }
    
    @GetMapping("{id}")
    public ProductDTO getProductById(@PathVariable("id") Long id) {
        return productService.getProductById(id);
    }
    
    @GetMapping("{id}/price")
    public BigDecimal getPriceByProductId(@PathVariable("id") Long id) {
        return productService.getPriceByProductId(id);
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDTO addProduct(@RequestBody @Valid NewProductRequestDTO productDTO) {
        return productService.addProduct(productDTO);
    }
    
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        productService.deleteProductById(id);
    }
    
    @PatchMapping("{id}/name")
    public int updateName(@PathVariable("id") Long id, @RequestBody String updatedName) throws BadRequestException {
        return productService.updateProductName(id, updatedName);
    }
    
    @PatchMapping("{id}/description")
    public int updateDescription(
            @PathVariable("id") Long id, @RequestBody String updatedDescription) throws BadRequestException {
        return productService.updateProductDescription(id, updatedDescription);
    }
    @PatchMapping("{id}/price")
    public int updatePrice(
            @PathVariable("id") Long id, @RequestBody BigDecimal updatedPrice) throws BadRequestException {
        return productService.updateProductPrice(id, updatedPrice);
    }
    
}
