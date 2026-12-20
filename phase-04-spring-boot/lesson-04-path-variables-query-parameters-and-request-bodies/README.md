# Lesson 4: Path Variables, Query Parameters and Request Bodies

## Overview

This lesson covered how Spring Boot REST controllers extract values from URLs and accept JSON data from HTTP requests.

## Learning Objectives

- Understand path variables.
- Extract URL values using `@PathVariable`.
- Read query parameters using `@RequestParam`.
- Accept JSON request bodies using `@RequestBody`.
- Filter products using Java Streams.
- Understand JSON deserialization.

## Technologies

- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC
- Java Records
- JSON

## Important Annotations

| Annotation      | Purpose                                  |
| --------------- | ---------------------------------------- |
| `@PathVariable` | Extracts values from URL paths           |
| `@RequestParam` | Extracts query parameters                |
| `@RequestBody`  | Converts incoming JSON into Java objects |
| `@GetMapping`   | Handles GET requests                     |
| `@PostMapping`  | Handles POST requests                    |

## API Endpoints

| Method | Endpoint                                    | Description                    |
| ------ | ------------------------------------------- | ------------------------------ |
| GET    | `/api/products`                             | Retrieves all products         |
| GET    | `/api/products/{id}`                        | Retrieves a product by ID      |
| GET    | `/api/products/search?name=Lap`             | Searches products by name      |
| GET    | `/api/products/price-filter?maxPrice=50000` | Filters by maximum price       |
| GET    | `/api/products/featured`                    | Retrieves the featured product |
| POST   | `/api/products`                             | Accepts a product JSON body    |

## Path Variables

Example:

```http
GET /api/products/3
```

Implementation:

```java
@GetMapping("/{id}")
public Product getProductById(@PathVariable Long id) {
    return products.stream()
        .filter(product -> product.id().equals(id))
        .findFirst()
        .orElse(null);
}
```

## Query Parameters

Example:

```http
GET /api/products/price-filter?maxPrice=50000
```

Implementation:

```java
@GetMapping("/price-filter")
public List<Product> getProductByFilter(
        @RequestParam double maxPrice) {

    return products.stream()
        .filter(product -> product.price() <= maxPrice)
        .toList();
}
```

## Request Bodies

Example request:

```json
{
  "id": 6,
  "name": "Webcam",
  "price": 75000
}
```

Implementation:

```java
@PostMapping
public Product createProduct(@RequestBody Product product) {
    return product;
}
```

## Key Concepts

- Path variables identify resources.
- Query parameters filter or customize requests.
- Request bodies carry data from clients to servers.
- Deserialization converts JSON into Java objects.
- Java record components are accessed using methods such as `product.price()`.
- Java Streams support filtering collections using `.filter()` and `.toList()`.

## Practical Test Results

- Product ID 3 returned Mouse successfully.
- Maximum price of 50,000 returned Keyboard and Mouse.
- POST request successfully accepted and returned Webcam.
- Application ran on port 8081.

Note: The POST demonstration echoes the submitted product; it does not persist it.

## Knowledge Check

Score: **6/6 (100%)**

All six questions answered correctly.

## Lesson Status

**Completed**

Next lesson: Services and Dependency Injection.
