package com.codewithkanye.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codewithkanye.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Search products by name, ignoring uppercase/lowercase
    List<Product> findByNameContainingIgnoreCase(String name);

    // Find products whose price is less than or equal to maxPrice
    List<Product> findByPriceLessThanEqual(double maxPrice);
}