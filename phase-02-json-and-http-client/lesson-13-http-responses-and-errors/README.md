# Lesson 13: Handling HTTP Responses and Errors

## Overview

This lesson covered how to handle HTTP responses and errors when building Java applications with the built-in `HttpClient`.

A successful HTTP request does not always mean the server returned the expected result. Applications must inspect HTTP status codes, process response bodies, and handle exceptions.

## Learning Objectives

- Understand HTTP status code categories.
- Identify common HTTP success and error codes.
- Read HTTP response status codes and bodies.
- Handle unsuccessful HTTP responses.
- Understand Java `try-catch` blocks.
- Handle `IOException` and `InterruptedException`.
- Configure request timeouts.
- Understand the difference between HTTP errors and Java exceptions.

## 1. HTTP Status Code Categories

| Category | Meaning |
|---|---|
| 1xx | Informational |
| 2xx | Success |
| 3xx | Redirection |
| 4xx | Client errors |
| 5xx | Server errors |

### Common HTTP Status Codes

**Success codes**
- `200 OK` — Request succeeded.
- `201 Created` — Resource created successfully.
- `202 Accepted` — Request accepted for processing.
- `204 No Content` — Request succeeded without a response body.

**Client error codes**
- `400 Bad Request` — Invalid request.
- `401 Unauthorized` — Authentication is missing or invalid.
- `403 Forbidden` — Access is refused.
- `404 Not Found` — Resource does not exist.
- `405 Method Not Allowed` — HTTP method is not supported.
- `409 Conflict` — Request conflicts with the current resource state.
- `422 Unprocessable Content` — Request content cannot be processed.
- `429 Too Many Requests` — Too many requests were made.

**Server error codes**
- `500 Internal Server Error` — Server encountered an unexpected problem.
- `502 Bad Gateway` — Invalid response from an upstream server.
- `503 Service Unavailable` — Server is temporarily unavailable.
- `504 Gateway Timeout` — Upstream server did not respond in time.

## 2. Reading HTTP Responses

Java's `HttpResponse` provides methods for inspecting a response.

```java
response.statusCode();
response.body();
response.headers();
```

- `statusCode()` returns the HTTP status code.
- `body()` returns the response body.
- `headers()` returns the response headers.

## 3. Handling HTTP Errors

Java's `HttpClient.send()` does not automatically throw an exception for HTTP errors such as 404 or 500.

We must inspect the status code ourselves.

```java
int statusCode = response.statusCode();

if (statusCode >= 200 && statusCode < 300) {
    System.out.println("Request successful!");
} else {
    System.out.println("Request failed!");
}
```

The response body can also contain useful information about why a request failed.

## 4. Java Exception Handling

A `try-catch` block allows an application to handle exceptions gracefully rather than terminating unexpectedly.

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("An error occurred: " + e.getMessage());
}
```

- `try` contains code that might cause an exception.
- `catch` handles the exception if it occurs.

### Common exceptions in Java HttpClient

**IOException**

Represents input/output problems, including network communication failures.

**InterruptedException**

Occurs when the thread waiting for a request is interrupted.

Restore the interrupt status with:

```java
Thread.currentThread().interrupt();
```

## 5. Request Timeouts

A timeout limits how long the client waits for a request to complete.

```java
.timeout(Duration.ofSeconds(10))
```

This configures a maximum request duration of ten seconds.

A timeout does not stop the server. It limits how long the client waits.

`HttpTimeoutException` is a subclass of `IOException`.

## 6. Practical Project

### Project Description

Created a Java application that sends HTTP GET requests and handles both successful and unsuccessful responses.

### Technologies

- Java 25
- Maven
- Java HttpClient
- JSONPlaceholder API
- HTTP status codes
- Java exception handling

### Project Structure

```text
lesson-13-http-responses-and-errors/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── codewithkanye/
                    └── Main.java
```

### Practical Tasks

| Task | Endpoint | Expected Result | Actual Result |
|---|---|---|---|
| A | `/posts/5` | 200 OK | 200 OK |
| B | `/posts/999999` | 404 Not Found | 404 Not Found |
| C | `httpbin.org/status/500` | 500 Internal Server Error | 500 Internal Server Error |

All three practical tasks executed successfully.

### Important Observation

The application correctly identified successful and unsuccessful HTTP responses using their status codes.

The 404 and 500 responses entered the error-handling branch instead of being treated as successful requests.

## 7. Assessment Results

| Assessment | Result |
|---|---:|
| Practical exercises | 3/3 successful |
| Written assessment | 6/7 |
| Knowledge check | 7/8 |
| Knowledge check percentage | 87.5% |

### Key Lessons Learned

- HTTP errors are different from Java exceptions.
- `HttpClient.send()` can return a response with a 4xx or 5xx status code.
- Always inspect the HTTP status code.
- Error response bodies may contain useful information.
- `try-catch` handles exceptions gracefully.
- `IOException` commonly represents network or I/O problems.
- `InterruptedException` indicates that a waiting thread was interrupted.
- Request timeouts prevent the client from waiting indefinitely.

## Phase 2 Progress

- [x] Lesson 1: Introduction to JSON
- [x] Lesson 2: JSON Data Types
- [x] Lesson 3: JSON Objects and Arrays
- [x] Lesson 4: Working with Nested JSON
- [x] Lesson 5: JSON Serialization and Deserialization
- [x] Lesson 6: JSON Processing in Java with Jackson
- [x] Lesson 7: Introduction to Java HttpClient
- [x] Lesson 8: Sending GET Requests
- [x] Lesson 9: Sending POST Requests with JSON
- [x] Lesson 10: Sending PUT and PATCH Requests
- [x] Lesson 11: Sending DELETE Requests
- [x] Lesson 12: HTTP Headers and API Authentication
- [x] Lesson 13: Handling HTTP Responses and Errors
- [ ] Lesson 14: Asynchronous HTTP Requests with sendAsync()
- [ ] Lesson 15: Build a Java External API Client

**Progress: 13/15 lessons completed (86.7%).**

## Next Lesson

**Lesson 14: Asynchronous HTTP Requests with `sendAsync()`**

Topics:
- Synchronous vs asynchronous requests.
- Understanding `CompletableFuture`.
- Using `sendAsync()`.
- Handling responses with callbacks.
- Handling asynchronous errors.
