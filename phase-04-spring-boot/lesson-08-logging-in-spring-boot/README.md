# Lesson 8 — Logging in Spring Boot

## Overview

This lesson introduced logging in Spring Boot using SLF4J. Logging helps developers monitor application activity, investigate errors, and understand what happens while an application runs.

## Learning Objectives

- Understand why logging is important.
- Understand the different logging levels.
- Use SLF4J with `Logger` and `LoggerFactory`.
- Add logs to Spring Boot services.
- Log application errors and validation failures.
- Configure logging levels using `application.yaml`.

## Logging Levels

| Level | Purpose |
|---|---|
| TRACE | Very detailed diagnostic information |
| DEBUG | Information useful during development |
| INFO | General application activity |
| WARN | Potential problems |
| ERROR | Serious failures and exceptions |

## SLF4J Logger Setup

```java
private static final Logger logger =
        LoggerFactory.getLogger(ProductService.class);
```

Required imports:

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
```

## Logging Examples

```java
logger.info("Fetching all products");

logger.info("Creating product: {}", request.name());

logger.debug("Searching for product with ID: {}", id);

logger.warn("No products found matching: {}", name);

logger.error("Product not found: {}", exception.getMessage());
```

The `{}` placeholder allows values to be inserted into log messages.

## application.yaml Configuration

Location: `src/main/resources/application.yaml`

```yaml
spring:
  application:
    name: codewithkanye-api

server:
  port: 8081

logging:
  level:
    root: INFO
    com.codewithkanye: DEBUG
```

This configuration sets the root logging level to INFO while enabling DEBUG logs for the application package.

## Practical Tests Completed

- Started the Spring Boot application successfully.
- Confirmed the application runs on port 8081.
- Verified INFO logs when fetching products.
- Verified DEBUG logs when searching for products.
- Verified WARN logs when no matching products were found.
- Verified ERROR logs when a product was not found.
- Confirmed that global exception handling logs errors correctly.

## Knowledge Assessment

**Final score: 5/5**

All five assessment questions were answered correctly.

## Key Takeaways

- Logging is better than relying on `System.out.println()`.
- SLF4J provides a consistent logging API.
- Different logging levels communicate different levels of importance.
- Logging levels can be configured in `application.yaml`.
- Logs make debugging and monitoring easier.

## Completion Checklist

- [x] Understand logging fundamentals.
- [x] Learn logging levels.
- [x] Configure SLF4J.
- [x] Add logs to ProductService.
- [x] Add logs to GlobalExceptionHandler.
- [x] Configure application.yaml.
- [x] Test logging output.
- [x] Pass final assessment.

**Status: COMPLETED**