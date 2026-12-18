# Lesson 3: Building REST Controllers

## Overview

This lesson covered how to build REST controllers using Spring Boot to handle HTTP requests and return JSON responses.

## Learning Objectives

- Understand the purpose of REST controllers.
- Use `@RestController` to define REST endpoints.
- Use `@GetMapping` to handle GET requests.
- Use `@RequestMapping` to define a shared URL prefix.
- Return Java objects and collections as JSON.
- Understand Java records as simple data carriers.

## Technologies

- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC
- JSON

## Project Structure

```text
spring-boot-demo/
└── src/
    └── main/
        └── java/
            └── com/
                └── codewithkanye/
                    ├── SpringBootDemoApplication.java
                    ├── HelloController.java
                    ├── Product.java
                    └── ProductController.java
```

## Product Record

```java
package com.codewithkanye;

public record Product(
    Long id,
    String name,
    double price
) {}
```

## Product Controller

```java
package com.codewithkanye;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Returns all products |
| GET | `/api/products/featured` | Returns one featured product |

## Important Annotations

- `@RestController`: Defines a REST controller.
- `@RequestMapping`: Defines a shared URL prefix.
- `@GetMapping`: Maps a GET request to a Java method.

## Key Concepts

- Java objects can be serialized into JSON responses.
- `List.of()` creates an immutable list.
- Java records provide a concise way to define data-carrying classes.
- Controllers handle HTTP requests and return responses.
- Business logic should eventually be separated into service classes.

## Testing

Application configuration uses port `8081`.

Start the application:

```bash
mvn spring-boot:run
```

Test in a browser:

```text
http://localhost:8081/api/products
http://localhost:8081/api/products/featured
```

### Test Results

- Product list endpoint: Successful.
- Featured product endpoint: Successful.
- JSON responses: Correct.
- Application startup: Successful.
- Maven: Successful.

## Knowledge Check

Score: **6/6 (100%)**

All six questions answered correctly.

## Lesson Status

**Completed**

Next lesson: Path Variables, Query Parameters and Request Bodies.
