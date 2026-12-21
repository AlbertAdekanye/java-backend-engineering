# Lesson 6 — DTOs and Request Validation

## Overview

This lesson introduces Data Transfer Objects (DTOs) and request validation in Spring Boot.

The goal is to separate incoming client data from the application's internal model and ensure that invalid data is rejected before it reaches the service layer.

## Technologies

- Java 25
- Spring Boot 4.2.1
- Maven
- Jakarta Validation
- Spring Web MVC

## Project Structure

```text
src/main/java/com/codewithkanye/
├── SpringBootDemoApplication.java
├── controller/
│   └── ProductController.java
├── dto/
│   ├── ProductRequest.java
│   └── ProductResponse.java
├── model/
│   └── Product.java
└── service/
    └── ProductService.java
```

## Concepts Learned

### 1. Data Transfer Objects (DTOs)

DTO stands for Data Transfer Object.

DTOs carry data between different parts of an application.

Two DTOs were introduced:

- `ProductRequest`: represents incoming product data from the client.
- `ProductResponse`: represents product data returned to the client.

### 2. Request Validation

Added the Spring Boot validation dependency:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

Validation annotations used:

| Annotation | Purpose |
|---|---|
| `@NotBlank` | Rejects null, empty, and whitespace-only strings |
| `@Size` | Restricts string length |
| `@Positive` | Requires a positive number |
| `@Valid` | Triggers validation |

### 3. Controller Integration

Used `@Valid` with `@RequestBody`:

```java
@PostMapping
public ProductResponse createProduct(
        @Valid @RequestBody ProductRequest request) {
    return productService.createProduct(request);
}
```

- `@RequestBody` converts incoming JSON into a Java object.
- `@Valid` triggers validation of that object.

Invalid request data normally produces HTTP 400 Bad Request.

### 4. Service Layer Updates

The service now:
- Accepts `ProductRequest`.
- Generates product IDs on the server.
- Creates and stores products in an in-memory `ArrayList`.
- Converts internal Product objects into ProductResponse DTOs.

The in-memory list is not persistent; its contents reset when the application restarts.

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| GET | `/api/products/search?name=Lap` | Search products |
| GET | `/api/products/price-filter?maxPrice=50000` | Filter by maximum price |
| POST | `/api/products` | Create a product |
| GET | `/api/products/featured` | Get featured product |
| GET | `/api/products/count` | Get product count |

## Example POST Request

```json
{
  "name": "Gaming Mouse",
  "price": 65000
}
```

## Validation Test Cases

| Input | Expected result |
|---|---|
| Valid product name and positive price | Accepted |
| Empty product name | HTTP 400 |
| Negative price | HTTP 400 |
| Missing product name | HTTP 400 |

## Key Lessons

- DTOs separate API data from internal application models.
- The server should control product ID generation.
- `@Valid` triggers validation.
- `@RequestBody` binds JSON to Java objects.
- `ArrayList` supports adding products, unlike the unmodifiable list returned by `List.of()`.
- Controllers handle HTTP requests while services handle application logic.

## Assessment

**Score: 6/6 (100%)**

All six assessment questions answered correctly.

## Completion Checklist

- [x] Created ProductRequest DTO.
- [x] Created ProductResponse DTO.
- [x] Added Spring Boot validation dependency.
- [x] Applied validation annotations.
- [x] Integrated `@Valid` into the controller.
- [x] Updated the service to use DTOs.
- [x] Completed the final assessment (6/6).

## Next Lesson

**Lesson 7 — Global Exception Handling**

Topics:
- Understanding exceptions in Spring Boot.
- Creating custom exceptions.
- Using `@ControllerAdvice`.
- Using `@ExceptionHandler`.
- Returning consistent error responses.
