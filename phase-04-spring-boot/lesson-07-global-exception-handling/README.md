# Lesson 7 — Global Exception Handling

## Overview

This lesson introduces global exception handling in Spring Boot.

The goal is to handle application errors consistently and return meaningful JSON error responses instead of exposing raw exceptions or returning null.

## Technologies

- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC
- Jakarta Validation

## Project Structure

```text
src/main/java/com/codewithkanye/
├── SpringBootDemoApplication.java
├── controller/
│   └── ProductController.java
├── dto/
│   ├── ProductRequest.java
│   └── ProductResponse.java
├── exception/
│   ├── ProductNotFoundException.java
│   └── GlobalExceptionHandler.java
├── model/
│   └── Product.java
└── service/
    └── ProductService.java
```

## Concepts Learned

### 1. Java Exceptions

An exception is an event that interrupts the normal execution of a program.

Examples include:
- `NullPointerException`
- `IllegalArgumentException`
- `MethodArgumentNotValidException`

### 2. Custom Exceptions

Created `ProductNotFoundException` by extending `RuntimeException`.

This exception represents a situation where a requested product does not exist.

```java
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}
```

### 3. Optional and orElseThrow()

Updated the product lookup method to throw an exception instead of returning null.

```java
.orElseThrow(() -> new ProductNotFoundException(
    "Product with ID " + id + " was not found"
));
```

### 4. Global Exception Handling

Created `GlobalExceptionHandler` using `@RestControllerAdvice`.

This allows exception handling to be centralized across REST controllers.

### 5. @ExceptionHandler

Used `@ExceptionHandler` to specify which exception a handler method should process.

Implemented handlers for:

- `ProductNotFoundException`
- `MethodArgumentNotValidException`

### 6. ResponseEntity

Used `ResponseEntity` to control HTTP status codes and response bodies.

Important HTTP statuses:

| Status | Meaning |
|---|---|
| 200 | OK |
| 400 | Bad Request |
| 404 | Not Found |

## Error Response Examples

### Product Not Found

Request:

```http
GET /api/products/100
```

Response:

```json
{
  "error": "Not Found",
  "message": "Product with ID 100 was not found",
  "status": 404
}
```

### Validation Error

Request:

```json
{
  "name": "",
  "price": 50000
}
```

Response:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "name: Product name is required"
}
```

## API Testing

| Test | Expected result | Outcome |
|---|---|---|
| Existing product | 200 OK | Passed |
| Non-existing product | 404 Not Found | Passed |
| Blank product name | 400 Bad Request | Passed |
| Negative product price | 400 Bad Request | Passed |

## Key Lessons

- Exceptions interrupt normal program execution.
- Custom exceptions represent application-specific errors.
- `RuntimeException` creates an unchecked exception.
- `orElseThrow()` throws an exception when an Optional is empty.
- `@RestControllerAdvice` handles exceptions globally.
- `@ExceptionHandler` handles specific exception types.
- `ResponseEntity` controls HTTP responses.
- Validation failures normally produce HTTP 400.
- Missing resources normally produce HTTP 404.

## Assessment

**Score: 6/6 (100%)**

All six assessment questions answered correctly.

## Completion Checklist

- [x] Created ProductNotFoundException.
- [x] Updated ProductService to use orElseThrow().
- [x] Created GlobalExceptionHandler.
- [x] Handled ProductNotFoundException.
- [x] Handled MethodArgumentNotValidException.
- [x] Tested missing product responses.
- [x] Tested validation error responses.
- [x] Completed final assessment (6/6).

## Next Lesson

**Lesson 8 — Logging in Spring Boot**

Topics:
- Understanding application logging.
- Using SLF4J and Logger.
- Logging at INFO, DEBUG, WARN and ERROR levels.
- Replacing System.out.println() with proper logging.
- Understanding useful log messages for debugging.
