
package com.codewithkanye.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codewithkanye.dto.ProductRequest;
import com.codewithkanye.dto.ProductResponse;
import com.codewithkanye.service.ProductService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.PatchMapping;
import com.codewithkanye.dto.ProductUpdateRequest;
import org.springframework.web.bind.annotation.DeleteMapping;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // Constructor Injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Get all products
    @GetMapping
    public List<ProductResponse> getProducts() {
        return productService.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ProductResponse getProductById(
            @PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Search products
    @GetMapping("/search")
    public List<ProductResponse> searchProducts(
            @RequestParam String name) {
        return productService.searchProducts(name);
    }

    // Filter products by price
    @GetMapping("/price-filter")
    public List<ProductResponse> getProductsByMaxPrice(
            @RequestParam double maxPrice) {
        return productService.getProductsByMaxPrice(maxPrice);
    }

    // Create product with validation
    @PostMapping
    public ProductResponse createProduct(
            @Valid @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }

    // Featured product
    @GetMapping("/featured")
    public ProductResponse getFeaturedProduct() {
        return productService.getFeaturedProduct();
    }

    // Get product count
    @GetMapping("/count")
    public long getProductCount() {
        return productService.getProductCount();
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {

        ProductResponse updatedProduct =
                productService.updateProduct(id, request);

        return ResponseEntity.ok(updatedProduct);
    }

    // Partially update product
    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponse> patchProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductUpdateRequest request) {

        ProductResponse updatedProduct =
                productService.patchProduct(id, request);

        return ResponseEntity.ok(updatedProduct);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long id) {
            
        productService.deleteProduct(id);
            
        return ResponseEntity.noContent().build();
    }
}