
package com.codewithkanye.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codewithkanye.model.Product;
import com.codewithkanye.service.ProductService;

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
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Search products
    @GetMapping("/search")
    public List<Product> searchProducts(
        @RequestParam String name
    ) {
        return productService.searchProducts(name);
    }

    // Filter products by price
    @GetMapping("/price-filter")
    public List<Product> getProductsByMaxPrice(
        @RequestParam double maxPrice
    ) {
        return productService.getProductsByMaxPrice(maxPrice);
    }

    // Create product
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    // Featured product
    @GetMapping("/featured")
    public Product getFeaturedProduct() {
        return productService.getFeaturedProduct();
    }

    // Get product count
    @GetMapping("/count")
    public int getProductCount() {
        return productService.getProductCount();
    }
}