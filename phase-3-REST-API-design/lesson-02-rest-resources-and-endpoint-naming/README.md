# Lesson 2: REST Resources and Endpoint Naming

## Overview

This lesson focuses on designing REST API endpoints using resource-oriented naming conventions.

I learned how to represent collections, individual resources, nested resources, and how to use path and query parameters.

## Learning Objectives

- Understand REST resources.
- Differentiate collection resources from individual resources.
- Apply plural naming conventions.
- Design nested resource endpoints.
- Understand parent-child resource relationships.
- Differentiate path parameters from query parameters.
- Design consistent REST API endpoints.

## 1. REST Resources

A resource is an entity or object managed by an application.

Examples:

- Users
- Products
- Orders
- Books
- Authors
- Members
- Reviews

Resources are generally represented using nouns in endpoint URLs.

Examples:

```http
/products
/users
/orders
/books
```

## 2. Collection Resources

A collection resource represents multiple resources.

Example:

```http
GET /products
```

This retrieves the collection of products.

## 3. Individual Resources

An individual resource represents one specific item identified by an ID.

Example:

```http
GET /products/25
```

This retrieves the product with ID 25.

## 4. Plural Naming Convention

A common REST convention is to use plural nouns for collection endpoints.

Recommended:

```http
GET /users
GET /products
GET /orders
GET /students
```

Avoid inconsistent or action-based naming:

```http
/getUsers
/createProduct
/deleteOrder
```

Even when retrieving one resource, keep the plural collection name:

```http
GET /products/25
```

## 5. Nested Resources

Nested resources represent relationships between resources.

For example, an author can have multiple books.

```http
GET /authors/4/books
```

A member can have multiple borrowing records.

```http
GET /members/8/borrowing-records
```

A product can have multiple reviews.

```http
GET /products/12/reviews
```

A post can have multiple comments.

```http
GET /posts/7/comments
```

### Nested Resource Structure

```text
/parent-resources/{parentId}/child-resources
```

The parent resource comes first, followed by its identifier and the related child resource collection.

## 6. Path Parameters

Path parameters identify specific resources.

Example:

```http
GET /products/25
```

Here, `25` identifies the product.

## 7. Query Parameters

Query parameters provide additional options for retrieving resources, such as filtering, sorting and pagination.

Examples:

```http
GET /products?category=electronics
GET /products?page=2
GET /products?limit=10
GET /products?sort=price
```

Multiple query parameters can be combined:

```http
GET /products?category=electronics&limit=10
```

## 8. Practical Exercise Results

| Task | Correct Endpoint |
|---|---|
| Retrieve all books | `GET /books` |
| Retrieve book ID 15 | `GET /books/15` |
| Retrieve books by author ID 4 | `GET /authors/4/books` |
| Retrieve member 8's borrowing records | `GET /members/8/borrowing-records` |
| Retrieve borrowing record ID 20 | `GET /borrowing-records/20` |

Additional reinforcement:

```http
GET /products/12/reviews
GET /posts/7/comments
```

## 9. Assessment

Knowledge check: **5/5 (100%)**

Practical exercise: **2/5 initially**

Reinforcement exercise: Successfully understood nested resource relationships and plural naming.

## 10. Key Takeaways

- Use nouns to represent resources.
- Use plural names for resource collections.
- Use IDs to identify individual resources.
- Use nested endpoints to represent parent-child relationships.
- Use path parameters to identify resources.
- Use query parameters for filtering, sorting and pagination.
- Keep endpoint names consistent and meaningful.

## Conclusion

This lesson strengthened my understanding of REST resource organization and endpoint naming.

I can now design resource-oriented endpoints for applications such as e-commerce platforms, library systems, school management systems and social platforms.

**Phase:** 03 — REST API Design  
**Lesson:** 02 — REST Resources and Endpoint Naming  
**Developer:** CodeWithKanye