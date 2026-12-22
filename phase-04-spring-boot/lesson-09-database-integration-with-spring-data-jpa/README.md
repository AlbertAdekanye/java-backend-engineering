# Lesson 9: Database Integration with Spring Data JPA

## Overview

This lesson introduced database integration in Spring Boot using Spring Data JPA and the H2 relational database.

The goal was to replace temporary in-memory product storage with persistent database storage.

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Data JPA
- Hibernate
- H2 Database
- SQL

## 1. Dependencies

Added the following dependencies:

- `spring-boot-starter-data-jpa`
- `h2`
- `spring-boot-h2console`

## 2. Database Configuration

Configured H2 in `application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:h2:file:./data/productsdb
    driver-class-name: org.h2.Driver
    username: sa
    password:

  jpa:
    hibernate:
      ddl-auto: update
      show-sql: true
    properties:
      hibernate:
        format_sql: true

  h2:
    console:
      enabled: true
      path: /h2-console

server:
  port: 8081
```

The file-based H2 database ensures that product records survive application restarts.

## 3. JPA Entity

Converted the `Product` record into a regular Java entity class.

Important annotations:

- `@Entity` — Marks the class as a JPA entity.
- `@Table` — Specifies the database table name.
- `@Id` — Identifies the primary key.
- `@GeneratedValue` — Generates primary key values automatically.
- `@Column` — Configures database column properties.

## 4. Repository

Created `ProductRepository`:

```java
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByPriceLessThanEqual(double maxPrice);
}
```

Spring Data JPA provides database operations without requiring manual SQL implementation.

## 5. Service Layer

Replaced the in-memory `ArrayList` with constructor-injected `ProductRepository`.

Implemented:

- `findAll()` — Retrieve all products.
- `findById()` — Retrieve a product by ID.
- `save()` — Create or update a product.
- `count()` — Count product records.
- `findByNameContainingIgnoreCase()` — Search product names.
- `findByPriceLessThanEqual()` — Filter products by maximum price.

The service continues mapping entities to `ProductResponse` DTOs.

## 6. Persistence Verification

Successfully created products and confirmed that they remained available after restarting Spring Boot.

Hibernate logs confirmed database INSERT and SELECT operations.

## 7. Database-Level Filtering

Replaced Java Stream filtering with Spring Data JPA derived query methods.

This allows the database to perform filtering rather than retrieving every record into application memory.

## 8. API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve a product |
| GET | `/api/products/search?name=samsung` | Search by name |
| GET | `/api/products/price-filter?maxPrice=1000000` | Filter by price |
| POST | `/api/products` | Create a product |
| GET | `/api/products/featured` | Retrieve featured product |
| GET | `/api/products/count` | Count products |

## 9. Assessment

Final assessment score: **6/6 (100%)**

Successfully demonstrated understanding of:

- Spring Data JPA
- Database persistence
- Repository methods
- Derived query methods
- Hibernate
- Database-level filtering

## Learning Outcomes

By completing this lesson, I can:

- Configure an H2 database in Spring Boot.
- Integrate Spring Data JPA.
- Create JPA entity classes.
- Build repository interfaces using `JpaRepository`.
- Perform database operations.
- Understand Hibernate-generated SQL.
- Implement derived query methods.
- Persist data across application restarts.
- Separate database entities from API response DTOs.

## Next Lesson

**Lesson 10: Build a Complete CRUD REST API**

The next lesson will bring together database persistence, DTOs, validation, exception handling, logging, and REST API design.