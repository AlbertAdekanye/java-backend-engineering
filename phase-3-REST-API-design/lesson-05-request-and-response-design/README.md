# Lesson 5: Request and Response Design

## Overview

This lesson covers how to design consistent HTTP requests and responses for REST APIs using JSON and Java Data Transfer Objects (DTOs).

## Learning Objectives

- Understand HTTP request and response structures.
- Understand Content-Type and Accept headers.
- Design JSON request bodies.
- Design JSON response bodies.
- Understand JSON objects and arrays.
- Understand Java DTOs.
- Separate API request and response models from database entities.

## 1. HTTP Request Structure

A typical HTTP request contains:

1. HTTP method
2. URL or endpoint
3. Headers
4. Optional request body

Example:

```http
POST /api/products HTTP/1.1
Content-Type: application/json
Accept: application/json
```

## 2. Content-Type vs Accept

- Content-Type describes the format of the request body.
- Accept specifies the response format preferred by the client.

Example:

```http
Content-Type: application/json
Accept: application/json
```

## 3. Designing Request Bodies

Example: Creating a product.

```http
POST /api/products
```

```json
{
  "name": "USB-C Hub",
  "price": 45000,
  "quantity": 12
}
```

The server normally generates the product ID automatically.

## 4. Designing Response Bodies

A successful product creation can return:

```http
HTTP/1.1 201 Created
Content-Type: application/json
```

```json
{
  "id": 15,
  "name": "USB-C Hub",
  "price": 45000,
  "quantity": 12
}
```

The response includes the generated ID.

## 5. JSON Objects and Arrays

A single product is represented by a JSON object:

```json
{
  "id": 10,
  "name": "USB-C Hub",
  "price": 45000,
  "quantity": 12
}
```

Multiple products are represented by a JSON array:

```json
[
  {
    "id": 10,
    "name": "USB-C Hub",
    "price": 45000,
    "quantity": 12
  },
  {
    "id": 11,
    "name": "Laptop Stand",
    "price": 30000,
    "quantity": 8
  }
]
```

## 6. PUT and PATCH Request Bodies

PUT replaces the resource representation according to the API's rules.

PATCH modifies selected fields.

Example PATCH request:

```http
PATCH /api/products/15
```

```json
{
  "price": 90000
}
```

## 7. Error Response Design

Example:

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Product with ID 999 was not found."
}
```

Consistent error responses help API clients understand failures.

## 8. Data Transfer Objects (DTOs)

DTOs define the data transferred between application layers or between clients and APIs.

### Request DTO

```java
import java.math.BigDecimal;

public record CreateProductRequest(
    String name,
    BigDecimal price,
    int quantity
) {}
```

### Response DTO

```java
import java.math.BigDecimal;

public record ProductResponse(
    Long id,
    String name,
    BigDecimal price,
    int quantity
) {}
```

### Why use DTOs?

- Control incoming and outgoing data.
- Avoid exposing unnecessary database fields.
- Keep API contracts separate from database entities.
- Improve maintainability.

## Key Takeaways

- Requests contain methods, URLs, headers and sometimes bodies.
- Content-Type describes the request body format.
- Accept describes the preferred response format.
- JSON objects represent individual resources.
- JSON arrays represent collections.
- DTOs control the data transferred through an API.
- Separate request and response DTOs provide better control over API data.

## Assessment

- Practical exercise: Completed
- Knowledge check: 4/5 (80%)
- JSON corrections: Completed
- Java record: Correct

**Status: Completed**