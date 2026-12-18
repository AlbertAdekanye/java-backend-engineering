# Lesson 8: API Versioning and Design Best Practices

## Overview

This lesson covers how REST APIs evolve over time without unexpectedly breaking existing clients. It also introduces API deprecation, backward compatibility, REST design best practices, OpenAPI documentation, and basic API versioning in Spring Boot.

## Learning Objectives

By the end of this lesson, I learned how to:

- Explain why API versioning is important.
- Identify common API versioning strategies.
- Distinguish breaking changes from non-breaking changes.
- Explain backward compatibility.
- Understand API deprecation.
- Apply REST API design best practices.
- Understand OpenAPI and Swagger UI.
- Recognize how API versions can be implemented in Spring Boot.

## 1. API Versioning

API versioning allows developers to introduce changes while maintaining compatibility with existing clients.

For example:

```http
GET /api/v1/products
GET /api/v2/products
```

Both versions can exist simultaneously.

## 2. API Versioning Strategies

### URI Path Versioning

The version appears in the URL.

```http
GET /api/v1/products
GET /api/v2/products
```

### Query Parameter Versioning

The version is specified as a query parameter.

```http
GET /api/products?version=1
```

### Header or Media Type Versioning

The version is communicated through an HTTP header.

```http
Accept: application/vnd.codewithkanye.v2+json
```

URI path versioning is straightforward and commonly used.

## 3. Breaking and Non-Breaking Changes

### Breaking Changes

Changes that can cause existing clients to stop working.

Examples:

- Removing an existing response field.
- Renaming a field and removing the old field.
- Changing a field's data type.
- Removing an existing endpoint.
- Making an optional request field required.

### Non-Breaking Changes

Changes that preserve existing client functionality.

Examples:

- Adding a new endpoint.
- Adding an optional request field.
- Adding a response field without changing existing fields.
- Changing internal implementation without changing the API contract.

## 4. Backward Compatibility

Backward compatibility means newer API implementations continue supporting clients that depend on older API contracts.

For example, an API can support both `/api/v1/products` and `/api/v2/products` while clients migrate gradually.

## 5. API Deprecation

Deprecation means an endpoint or API version is no longer recommended and may be removed in the future.

A responsible deprecation process should:

1. Announce the planned change.
2. Notify API consumers.
3. Provide migration documentation.
4. Give clients time to migrate.
5. Retire the old version according to the announced schedule.

## 6. REST API Design Best Practices

- Use resource-based URLs.
- Use plural resource names, such as `/products`.
- Use HTTP methods according to their intended purpose.
- Return appropriate HTTP status codes.
- Keep JSON request and response structures consistent.
- Validate incoming data.
- Return meaningful error responses.
- Apply authentication and authorization where required.
- Document API endpoints clearly.
- Maintain backward compatibility where practical.

## 7. OpenAPI and Swagger

OpenAPI is a specification for describing REST API contracts.

Swagger tools can help developers:

- Document API endpoints.
- Describe request and response structures.
- Display supported HTTP methods.
- Test API endpoints through a browser interface.

## 8. Spring Boot Preview

Spring Boot supports versioned controllers using request mappings.

Example:

```java
@RestController
@RequestMapping("/api/v1/products")
public class ProductV1Controller {

    @GetMapping
    public String getProducts() {
        return "Products from API v1";
    }
}
```

A separate controller can handle `/api/v2/products`.

## Practical Assessment

### Task 1: Versioned Endpoints

Score: 2/4.

Correct endpoint patterns include:

```http
GET /api/v1/products
GET /api/v1/products/15
POST /api/v2/products
GET /api/v2/products/15/reviews
```

### Task 2: Breaking vs Non-Breaking Changes

Score: 5/5.

All five classifications were correct.

### Task 3: Product Creation Response

The corrected response:

```json
{
  "status": 201,
  "data": {
    "id": 25,
    "name": "Wireless Mouse",
    "price": 25000,
    "quantity": 15
  }
}
```

### Knowledge Check

Score: 8/8 (100%).

All eight questions were answered correctly.

## Key Takeaways

- API versioning helps APIs evolve safely.
- Breaking changes can disrupt existing clients.
- Backward compatibility supports older clients.
- Deprecation should be communicated clearly.
- `201 Created` is appropriate when a resource is successfully created.
- OpenAPI provides a standard way to describe API contracts.
- Good REST API design prioritizes consistency, clarity, and compatibility.

## Phase Completion

Phase 3: REST API Design

Status: Completed.

All 8 lessons completed.

Next phase: Phase 4 — Spring Boot.
