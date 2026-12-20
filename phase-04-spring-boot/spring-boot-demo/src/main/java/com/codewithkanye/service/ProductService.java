
package com.codewithkanye.service;

import com.codewithkanye.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = List.of(
        new Product(1L, "Laptop", 850000),
        new Product(2L, "Keyboard", 45000),
        new Product(3L, "Mouse", 25000)
    );

    // Get all products
    public List<Product> getAllProducts() {
        return products;
    }

    // Get product by ID
    public Product getProductById(Long id) {
        return products.stream()
            .filter(product -> product.id().equals(id))
            .findFirst()
            .orElse(null);
    }

    // Search products by name
    public List<Product> searchProducts(String name) {
        return products.stream()
            .filter(product ->
                product.name().toLowerCase()
                    .contains(name.toLowerCase())
            )
            .toList();
    }

    // Filter products by maximum price
    public List<Product> getProductsByMaxPrice(double maxPrice) {
        return products.stream()
            .filter(product -> product.price() <= maxPrice)
            .toList();
    }

    // Get featured product
    public Product getFeaturedProduct() {
        return new Product(4L, "Gaming Monitor", 350000);
    }

    // Receive a product
    public Product createProduct(Product product) {
        return product;
    }
}