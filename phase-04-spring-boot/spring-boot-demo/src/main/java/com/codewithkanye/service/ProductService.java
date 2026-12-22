package com.codewithkanye.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.codewithkanye.dto.ProductRequest;
import com.codewithkanye.dto.ProductResponse;
import com.codewithkanye.dto.ProductUpdateRequest;
import com.codewithkanye.exception.ProductNotFoundException;
import com.codewithkanye.model.Product;
import com.codewithkanye.repository.ProductRepository;

@Service
public class ProductService {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Get all products
    public List<ProductResponse> getAllProducts() {
        logger.info("Fetching all products");

        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Get product by ID
    public ProductResponse getProductById(Long id) {
        logger.debug("Searching for product with ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product with ID " + id + " was not found"
                ));

        return toResponse(product);
    }

    // Create product
    public ProductResponse createProduct(ProductRequest request) {
        logger.info("Creating product: {}", request.name());

        Product product = new Product(
                null,
                request.name(),
                request.price()
        );

        Product savedProduct = productRepository.save(product);

        logger.info("Product created successfully with ID: {}",
                savedProduct.getId());

        return toResponse(savedProduct);
    }

    // Search products
    public List<ProductResponse> searchProducts(String name) {
        logger.info("Searching products with name: {}", name);

        return productRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Filter products by maximum price
    public List<ProductResponse> getProductsByMaxPrice(double maxPrice) {
        logger.info("Filtering products with maximum price: {}", maxPrice);

        return productRepository
                .findByPriceLessThanEqual(maxPrice)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Get product count
    public long getProductCount() {
        return productRepository.count();
    }

    // Get featured product
    public ProductResponse getFeaturedProduct() {
        logger.info("Fetching featured product");

        Product product = productRepository.findById(4L)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Featured product was not found"
                ));

        return toResponse(product);
    }

    // Convert Product entity to ProductResponse DTO
    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }

    // Update an existing product
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        logger.info("Updating product with ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product with ID " + id + " was not found"
                ));

        product.setName(request.name());
        product.setPrice(request.price());

        Product updatedProduct = productRepository.save(product);

        logger.info("Product updated successfully with ID: {}", id);

        return toResponse(updatedProduct);
    }

    // Partially update a product
    public ProductResponse patchProduct(
            Long id,
            ProductUpdateRequest request) {

        logger.info("Partially updating product with ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product with ID " + id + " was not found"
                ));

        if (request.name() != null) {
            product.setName(request.name());
        }

        if (request.price() != null) {
            product.setPrice(request.price());
        }

        Product updatedProduct = productRepository.save(product);

        logger.info("Product partially updated successfully with ID: {}", id);

        return toResponse(updatedProduct);
    }

    // Delete product
    public void deleteProduct(Long id) {
        logger.info("Deleting product with ID: {}", id);
    
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product with ID " + id + " was not found"
                ));
            
        productRepository.delete(product);
            
        logger.info("Product deleted successfully with ID: {}", id);
    }
}