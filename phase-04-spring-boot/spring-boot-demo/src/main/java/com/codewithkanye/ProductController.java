package com.codewithkanye;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping
    public List<Product> getProducts() {

        return List.of(
            new Product(1L, "Laptop", 850000),
            new Product(2L, "Keyboard", 45000),
            new Product(3L, "Mouse", 25000)
        );
    }

    @GetMapping("/featured")
    public Product getFeaturedProduct() {
      return new Product(4L, "Gaming Monitor", 350000);
    }
}