
package com.codewithkanye.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.codewithkanye.dto.ProductRequest;
import com.codewithkanye.dto.ProductResponse;
import com.codewithkanye.exception.ProductNotFoundException;
import com.codewithkanye.model.Product;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ProductService {
    
    private static final Logger logger =
        LoggerFactory.getLogger(ProductService.class);

    private final List<Product> products = new ArrayList<>(
        List.of(
            new Product(1L, "Laptop", 850000),
            new Product(2L, "Keyboard", 45000),
            new Product(3L, "Mouse", 25000)
        )
    );

    private Long nextProductId = 5L;

    // Convert Product to ProductResponse
    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
            product.id(),
            product.name(),
            product.price()
        );
    }

    // Get all products
    public List<ProductResponse> getAllProducts() {
        logger.info("Fetching all products");
        return products.stream()
            .map(this::toResponse)
            .toList();
    }

    // Get product by ID
    public ProductResponse getProductById(Long id) {

        logger.debug("Searching for product with ID: {}", id);

        return products.stream()
            .filter(product -> product.id().equals(id))
            .findFirst()
            .map(this::toResponse)
            .orElseThrow(() -> new ProductNotFoundException(
                "Product with ID " + id + " was not found"
            ));
    }

    // Search products

    public List<ProductResponse> searchProducts(String name) {
    
        logger.info("Searching products with name: {}", name);
    
        List<ProductResponse> results = products.stream()
                .filter(product -> product.name()
                        .toLowerCase()
                        .contains(name.toLowerCase()))
                .map(this::toResponse)
                .toList();
    
        if (results.isEmpty()) {
            logger.warn("No products found matching: {}", name);
        }
    
        return results;
    }


    // Filter products by maximum price
    public List<ProductResponse> getProductsByMaxPrice(double maxPrice) {
        return products.stream()
            .filter(product -> product.price() <= maxPrice)
            .map(this::toResponse)
            .toList();
    }

    // Get featured product
    public ProductResponse getFeaturedProduct() {
        return new ProductResponse(
            4L,
            "Gaming Monitor",
            350000
        );
    }

    // Create product
    public ProductResponse createProduct(ProductRequest request) {
        logger.info("Creating product: {}", request.name());

        Product product = new Product(
            nextProductId++,
            request.name(),
            request.price()
        );

        products.add(product);

        return toResponse(product);
    }

    // Get product count
    public int getProductCount() {
        return products.size();
    }
}