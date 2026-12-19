
package com.codewithkanye;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final List<Product> products = List.of(
        new Product(1L, "Laptop", 850000),
        new Product(2L, "Keyboard", 45000),
        new Product(3L, "Mouse", 25000)
    );

    // Get all products
    @GetMapping
    public List<Product> getProducts() {
        return products;
    }

    // Get a product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return products.stream()
            .filter(product -> product.id().equals(id))
            .findFirst()
            .orElse(null);
    }

    // Search products by name
    @GetMapping("/search")
    public List<Product> searchProducts(
        @RequestParam String name
    ) {
        return products.stream()
            .filter(product ->
                product.name().toLowerCase()
                    .contains(name.toLowerCase())
            )
            .toList();
    }

    // Filter products by maximum price
    @GetMapping("/price-filter")
    public List<Product> getProductByFilter(
            @RequestParam double maxPrice) {
            
        return products.stream()
            .filter(product -> product.price() <= maxPrice)
            .toList();
    }

    // Create a product (demonstration only; no database yet)
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return product;
    }

    // Get featured product
    @GetMapping("/featured")
    public Product getFeaturedProduct() {
        return new Product(4L, "Gaming Monitor", 350000);
    }
}