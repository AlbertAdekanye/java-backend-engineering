# Lesson 3: HTTP Methods and CRUD Mapping

## Overview

This lesson explores how REST APIs use HTTP methods to perform CRUD operations on resources.

## Learning Objectives

- Understand CRUD operations.
- Map HTTP methods to CRUD operations.
- Understand the differences between PUT and PATCH.
- Understand safe and idempotent HTTP methods.
- Design REST API endpoints and JSON request bodies.

## 1. CRUD Operations

CRUD stands for:

- **Create:** Add a new resource.
- **Read:** Retrieve an existing resource.
- **Update:** Modify an existing resource.
- **Delete:** Remove a resource.

## 2. HTTP Methods and CRUD Mapping

| HTTP Method | CRUD Operation | Purpose |
|---|---|---|
| POST | Create | Create a resource |
| GET | Read | Retrieve resources |
| PUT | Update | Replace a resource representation |
| PATCH | Update | Partially modify a resource |
| DELETE | Delete | Remove a resource |

## 3. POST — Create

Endpoint:

`POST /products`

Request body:

```json
{
  "name": "Wireless Mouse",
  "price": 25000,
  "quantity": 30
}
```

A successful resource creation commonly returns `201 Created`.

## 4. GET — Read

Retrieve all products:

`GET /products`

Retrieve one product:

`GET /products/15`

A successful retrieval commonly returns `200 OK`.

## 5. PUT — Replace

PUT replaces the resource representation with the supplied data, according to the API's update rules.

Endpoint:

`PUT /products/15`

Request body:

```json
{
  "name": "Mechanical Keyboard",
  "price": 85000,
  "quantity": 20
}
```

Common responses: `200 OK` or `204 No Content`.

PUT is idempotent.

## 6. PATCH — Partial Update

PATCH modifies selected fields of a resource.

Endpoint:

`PATCH /products/15`

Request body:

```json
{
  "quantity": 45
}
```

Common responses: `200 OK` or `204 No Content`.

PATCH is not necessarily idempotent; it depends on the patch operation.

## 7. DELETE — Remove

Endpoint:

`DELETE /products/15`

A common successful response is `204 No Content`.

DELETE is idempotent in terms of its intended resulting resource state.

## 8. Safe and Idempotent Methods

| Method | Safe | Idempotent |
|---|---|---|
| GET | Yes | Yes |
| POST | No | Generally no |
| PUT | No | Yes |
| PATCH | No | Not necessarily |
| DELETE | No | Yes |

- **Safe:** The method is intended not to change server state.
- **Idempotent:** Repeating the same request has the same intended effect on server state.

## Key Takeaways

- POST creates resources.
- GET retrieves resources.
- PUT replaces resource representations.
- PATCH modifies selected fields.
- DELETE removes resources.
- JSON numbers must not contain thousands separators.
- Use plural resource names such as `/products`.

## Assessment

- Practical endpoints: 6/6
- JSON request bodies: 3/3
- Knowledge check: 4/5 (80%)

**Status: Completed**