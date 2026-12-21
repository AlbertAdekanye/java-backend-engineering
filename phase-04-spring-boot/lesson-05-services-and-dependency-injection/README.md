# Lesson 5: Services and Dependency Injection

## Overview

This lesson covered how to separate business logic from REST controllers using the Service Layer pattern and how Spring Boot manages dependencies through Dependency Injection.

## Learning Objectives

- Understand service classes.
- Understand the Service Layer architecture.
- Use the `@Service` annotation.
- Understand Dependency Injection (DI).
- Implement constructor injection.
- Understand Spring-managed beans.
- Use `final` for dependency references.
- Separate business logic from HTTP request handling.

## Technologies

- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC
- Java Records
- Java Streams

## Important Annotations

| Annotation | Purpose |
|---|---|
| `@Service` | Identifies a service component |
| `@RestController` | Identifies a REST controller |
| `@Autowired` | Supports dependency injection |
| `@Component` | Identifies a Spring-managed component |

## Project Structure

```text
src/main/java/com/codewithkanye/
│
├── SpringBootDemoApplication.java
│
├── controller/
│   └── ProductController.java
│
├── model/
│   └── Product.java
│
└── service/
    └── ProductService.java
```

## Service Layer

The `ProductService` class contains the application's product business logic.

It is registered as a Spring-managed bean using:

```java
@Service
public class ProductService {
    // Business logic
}
```

## Dependency Injection

The `ProductController` depends on `ProductService`.

Constructor injection is implemented as follows:

```java
private final ProductService productService;

public ProductController(ProductService productService) {
    this.productService = productService;
}
```

Spring automatically provides the required service dependency.

Because the controller has only one constructor, `@Autowired` is not required.

## ProductService Responsibilities

The service implements the following methods:

- `getAllProducts()`
- `getProductById(Long id)`
- `searchProducts(String name)`
- `getProductsByMaxPrice(double maxPrice)`
- `getFeaturedProduct()`
- `createProduct(Product product)`
- `getProductCount()`

## Key Concepts

- Controllers handle HTTP requests.
- Services contain business logic.
- Dependency Injection reduces tight coupling.
- Spring manages objects known as beans.
- Constructor injection provides dependencies through constructors.
- `final` prevents reassignment of dependency references.
- `List.of()` creates an unmodifiable list.
- Java Streams support collection filtering.

## Important Note

The current `createProduct()` implementation returns the submitted product without saving it.

The product list is immutable and stored in memory. No database persistence has been implemented yet.

## Knowledge Check

Score: **6/6 (100%)**

All six questions answered correctly.

## Lesson Status

**Completed**

Next lesson: To be confirmed in the Phase 4 learning sequence.