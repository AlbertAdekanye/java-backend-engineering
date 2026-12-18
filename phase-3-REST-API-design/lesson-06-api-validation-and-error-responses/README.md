# Lesson 6: API Validation and Error Responses

## Overview

This lesson covers how REST APIs validate incoming data, handle invalid requests, and return meaningful error responses.

## Learning Objectives

- Understand why API validation is important.
- Identify common validation rules.
- Implement manual validation in Java.
- Design structured JSON error responses.
- Distinguish validation errors from business-rule violations.
- Understand Spring Boot validation and global exception handling.

## 1. What Is API Validation?

API validation checks incoming data before the application processes or stores it.

Examples:
- Product name must not be blank.
- Price must be greater than zero.
- Quantity cannot be negative.
- SKU must be unique.

Never assume that data received from a client is valid.

## 2. Common Validation Rules

| Rule | Description |
|---|---|
| Required | A field must be provided. |
| Numeric | A value must be a valid number. |
| Range | A value must fall within an allowed range. |
| Uniqueness | A value must not already exist. |
| Length | Text must meet length requirements. |

## 3. Java Validation

Example request record:

```java
import java.math.BigDecimal;

public record CreateProductRequest(
    String name,
    BigDecimal price,
    int quantity
) {}
```

Example validator:

```java
import java.math.BigDecimal;

public class ProductValidator {

    public static void validate(CreateProductRequest request) {

        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException(
                "Product name is required."
            );
        }

        if (request.price() == null ||
            request.price().compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                "Price must be greater than zero."
            );
        }

        if (request.quantity() < 0) {
            throw new IllegalArgumentException(
                "Quantity cannot be negative."
            );
        }
    }
}
```

## 4. Error Response Design

Example validation error:

```json
{
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "name": "Product name is required.",
    "price": "Price must be greater than zero.",
    "quantity": "Quantity cannot be negative."
  }
}
```

Field-specific errors help frontend applications display messages beside the relevant input fields.

## 5. HTTP Status Codes for Errors

| Status | Meaning | Example |
|---|---|---|
| 400 | Bad Request | Invalid product data |
| 401 | Unauthorized | Missing or invalid authentication |
| 403 | Forbidden | User lacks permission |
| 404 | Not Found | Product does not exist |
| 409 | Conflict | Duplicate SKU |
| 422 | Unprocessable Content | Semantically invalid request |
| 500 | Internal Server Error | Unexpected server failure |

A duplicate SKU is normally handled as `409 Conflict`.

## 6. Validation vs Business Rules

**Validation errors:**
- Blank product name.
- Negative price.
- Negative quantity.

**Business-rule violations:**
- Removing more stock than available.
- Attempting an operation on a discontinued product.

Duplicate SKU checks belong in the service/repository layer, backed by a database unique constraint.

## 7. Spring Boot Validation Preview

Common Jakarta Bean Validation annotations:

- `@NotNull`
- `@NotBlank`
- `@NotEmpty`
- `@Positive`
- `@PositiveOrZero`
- `@Size`
- `@DecimalMin`
- `@Email`

Spring Boot controllers can use `@Valid` to trigger validation on request objects.

## 8. Global Exception Handling

Spring Boot provides:

- `@RestControllerAdvice` — centralizes exception handling.
- `@ExceptionHandler` — handles specific exception types.

This keeps error-handling logic out of individual controller methods.

## Key Takeaways

- Always validate client input.
- Use `isBlank()` for required text fields.
- Use `BigDecimal.compareTo()` for monetary comparisons.
- Return structured and meaningful error responses.
- Use `400` for invalid request data and `409` for resource conflicts.
- Separate validation from business logic.
- Enforce important uniqueness rules in the database too.

## Assessment Results

- Practical tasks: 12/12 (100%)
- Knowledge check: 5/5 (100%)

**Status: Completed**
