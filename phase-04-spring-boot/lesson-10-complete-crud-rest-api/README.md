# Lesson 10 — Building a Complete CRUD REST API

## Overview

This lesson focused on building a complete REST API using Spring Boot, Spring Data JPA, and an H2 database.

The API supports creating, retrieving, updating, partially updating, and deleting products.

It combines concepts from previous lessons, including dependency injection, DTOs, validation, exception handling, logging, and database persistence.

## Learning Objectives

- Implement complete CRUD operations.
- Understand the difference between PUT and PATCH.
- Use Spring Data JPA to persist data.
- Return appropriate HTTP status codes.
- Validate incoming requests.
- Handle missing resources with custom exceptions.
- Combine controllers, services, repositories, entities, and DTOs.

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Hibernate
- Jakarta Validation
- Maven
- VS Code

## Project Structure

```text
src/main/java/com/codewithkanye/
├── SpringBootDemoApplication.java
├── controller/
│   └── ProductController.java
├── dto/
│   ├── ProductRequest.java
│   ├── ProductResponse.java
│   └── ProductUpdateRequest.java
├── exception/
│   ├── ProductNotFoundException.java
│   └── GlobalExceptionHandler.java
├── model/
│   └── Product.java
├── repository/
│   └── ProductRepository.java
└── service/
    └── ProductService.java
```

## CRUD Operations

Base URL:

```text
http://localhost:8081/api/products
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create a product |
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve one product |
| PUT | `/api/products/{id}` | Replace product details |
| PATCH | `/api/products/{id}` | Partially update a product |
| DELETE | `/api/products/{id}` | Delete a product |

## HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | OK |
| 201 | Created (when configured for successful creation) |
| 204 | No Content |
| 400 | Bad Request |
| 404 | Not Found |

## Key Concepts Learned

### 1. CRUD Operations

CRUD stands for:

- Create
- Read
- Update
- Delete

### 2. PUT vs PATCH

- PUT replaces the complete resource representation.
- PATCH updates selected fields without requiring all fields.

### 3. DTOs

- `ProductRequest` receives incoming product data.
- `ProductResponse` controls outgoing product data.
- `ProductUpdateRequest` supports partial updates.

### 4. Dependency Injection

Spring manages dependencies and injects them into the classes that need them.

### 5. Spring Data JPA

`ProductRepository` extends `JpaRepository`, providing database operations such as:

- `save()`
- `findAll()`
- `findById()`
- `delete()`
- `count()`

### 6. Validation

`@Valid`, `@NotBlank`, `@Size`, and `@Positive` validate incoming product data.

### 7. Exception Handling

`@RestControllerAdvice` centralizes exception handling.

`ProductNotFoundException` handles requests for products that do not exist.

### 8. Logging

SLF4J logging helps track application activities, successful operations, and errors.

## Practical Assessment

All six practical tasks were completed successfully:

- [x] Create a product using POST.
- [x] Retrieve a product using GET.
- [x] Update a product using PUT.
- [x] Partially update a product using PATCH.
- [x] Delete a product using DELETE.
- [x] Test validation and exception handling.

## Final Assessment

- Knowledge check: 5/5 (100%)
- Practical assessment: 6/6 tasks completed.
- Architecture assessment: 4.5/5 (90%).

## How to Run the Application

Start the application:

```bash
mvn spring-boot:run
```

The API runs on:

```text
http://localhost:8081
```

## What I Learned

I learned how to build a complete REST API using Spring Boot and how its components work together.

I now understand how controllers receive requests, services handle business logic, repositories communicate with databases, and DTOs control API data.

I also gained practical experience implementing CRUD operations, validating requests, handling exceptions, and persisting data with Spring Data JPA.

## Phase 4 Completion

**Status: COMPLETED**

I have completed all 10 lessons in Phase 4 — Spring Boot, progressing from basic REST controllers to building a complete database-backed CRUD REST API.

**Developer:** Albert Adekanye  
**Brand:** CodeWithKanye