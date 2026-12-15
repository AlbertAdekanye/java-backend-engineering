# Lesson 1: Introduction to REST API Design

## Overview

This lesson introduces REST API design and the architectural principles used to build predictable, scalable and maintainable backend APIs.

I learned how frontend applications communicate with backend services, how REST organizes APIs around resources, and how HTTP methods describe operations performed on those resources.

## Learning Objectives

- Understand what an API is.
- Understand REST and RESTful APIs.
- Understand REST resources.
- Learn resource-oriented endpoint naming.
- Understand HTTP methods in REST.
- Understand stateless communication.
- Understand how a REST API connects frontend applications to backend services.

## 1. What Is an API?

API stands for Application Programming Interface.

An API provides an interface that allows different software applications to communicate with each other.

For example, a frontend application can send an HTTP request to a backend API to retrieve information from a database.

The backend processes the request and returns a response, commonly in JSON format.

## 2. What Is REST?

REST stands for Representational State Transfer.

It is an architectural style for designing network-based applications.

REST APIs commonly use:

- HTTP methods.
- Resource-based URLs.
- JSON data exchange.
- HTTP status codes.
- Stateless communication.

An API that follows REST principles is commonly called a RESTful API.

## 3. Understanding REST Resources

A resource represents an entity or object that an application manages.

Examples in a school management system include:

- Students
- Courses
- Teachers
- Payments

Resources are typically represented using nouns in endpoint URLs.

Examples:

```http
/students
/courses
/teachers
/payments
```

## 4. Resource-Oriented Endpoint Naming

REST APIs generally identify resources through URLs and use HTTP methods to describe the operation.

Preferred:

```http
GET /students
GET /students/10
POST /students
DELETE /students/10
```

Avoid action-based endpoint names such as:

```http
/getStudents
/createStudent
/deleteStudent
```

## 5. HTTP Methods in REST

| Method | Purpose |
|---|---|
| GET | Retrieve resources |
| POST | Create a resource |
| PUT | Replace a resource |
| PATCH | Partially update a resource |
| DELETE | Delete a resource |

The URL identifies the resource, while the HTTP method describes the operation.

## 6. Stateless Communication

REST APIs are generally designed to be stateless.

Each request must contain the information required by the server to process it.

The server should not depend on remembering previous requests to understand the current request.

For example:

```http
GET /students/10
Authorization: Bearer your-token
Accept: application/json
```

## 7. Practical REST API Example

Consider a student management API.

Request:

```http
GET /students/10
```

Response:

```json
{
  "id": 10,
  "name": "Albert",
  "course": "Computer Science",
  "level": 400
}
```

The frontend receives the JSON response and displays the student's information.

## 8. Knowledge Check

Score: **5/5 (100%)**

- [x] Identified the meaning of REST.
- [x] Understood REST resources.
- [x] Identified GET as a retrieval method.
- [x] Understood stateless communication.
- [x] Identified resource-oriented endpoint naming.

## Key Takeaways

- API means Application Programming Interface.
- REST means Representational State Transfer.
- REST organizes APIs around resources.
- Resource URLs should generally use nouns.
- HTTP methods describe operations on resources.
- Stateless communication means each request carries the necessary information for processing.

## Conclusion

This lesson introduced the fundamentals of REST API design.

These concepts provide the foundation for designing professional backend APIs and will be applied in the upcoming lessons.

**Phase:** 03 — REST API Design  
**Lesson:** 01 — Introduction to REST API Design  
**Assessment:** 5/5 (100%)  
**Developer:** CodeWithKanye