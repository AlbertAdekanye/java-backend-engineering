# Lesson 10: Sending PUT and PATCH Requests

## Overview

This lesson covers how to update existing resources using HTTP PUT and PATCH requests with Java's built-in HttpClient.

It explains the difference between full resource replacement and partial resource modification, including how to construct and send both types of requests.

## Learning Objectives

- Understand HTTP PUT requests.
- Understand HTTP PATCH requests.
- Differentiate between PUT and PATCH.
- Understand idempotency.
- Build PUT requests using Java HttpClient.
- Build PATCH requests using the `.method()` builder method.
- Send JSON request bodies.
- Inspect HTTP responses.

## Technologies Used

- Java 25
- Maven
- Java HttpClient
- JSON
- JSONPlaceholder API

## 1. HTTP PUT Requests

PUT is an HTTP method commonly used to replace an existing resource representation.

Example endpoint:

`https://jsonplaceholder.typicode.com/posts/1`

Example request body:

```json
{
  "id": 1,
  "title": "Updated Java Backend Course",
  "body": "Learning Java backend engineering",
  "userId": 1
}
```

A PUT request commonly sends the complete resource representation.

## 2. HTTP PATCH Requests

PATCH is an HTTP method used to partially modify an existing resource.

Example request body:

```json
{
  "title": "Updated Java Backend Engineering"
}
```

Only the specified fields are intended to change.

## 3. PUT vs PATCH

| PUT | PATCH |
|---|---|
| Replaces a resource representation | Partially modifies a resource |
| Commonly sends the complete resource | Commonly sends only changed fields |
| Idempotent by HTTP semantics | Not necessarily idempotent |
| Used for full updates | Used for partial updates |

## 4. Understanding Idempotency

An operation is idempotent when repeating the same request produces the same intended server state as performing it once.

PUT is idempotent according to HTTP semantics.

PATCH is not guaranteed to be idempotent, although individual PATCH operations can be designed to be idempotent.

## 5. Implementing PUT with Java HttpClient

```java
HttpRequest putRequest = HttpRequest.newBuilder()
        .uri(URI.create(
            "https://jsonplaceholder.typicode.com/posts/1"
        ))
        .header("Content-Type", "application/json")
        .PUT(HttpRequest.BodyPublishers.ofString(putJson))
        .build();
```

The `.PUT()` method specifies the PUT request and accepts a request body publisher.

## 6. Implementing PATCH with Java HttpClient

Java's HttpRequest.Builder does not provide a dedicated `.PATCH()` method.

Instead, we use:

```java
HttpRequest patchRequest = HttpRequest.newBuilder()
        .uri(URI.create(
            "https://jsonplaceholder.typicode.com/posts/1"
        ))
        .header("Content-Type", "application/json")
        .method(
            "PATCH",
            HttpRequest.BodyPublishers.ofString(patchJson)
        )
        .build();
```

The `.method()` method allows us to specify PATCH and supply its request body.

## 7. Sending Requests

Both requests use the same approach to send and process responses:

```java
HttpResponse<String> response = client.send(
        request,
        HttpResponse.BodyHandlers.ofString()
);

System.out.println("Status Code: " + response.statusCode());
System.out.println("Response Body: " + response.body());
```

## 8. Practical Implementation

The application successfully performed both PUT and PATCH requests against JSONPlaceholder.

### PUT Request

Submitted data:

```json
{
  "id": 1,
  "title": "CodeWithKanye Technologies",
  "body": "Building professional backend applications with Java",
  "userId": 10
}
```

Result:
- HTTP Status: 200 OK
- Resource ID: 1
- Updated title: CodeWithKanye Technologies
- Updated userId: 10

### PATCH Request

Submitted data:

```json
{
  "title": "Mastering Java Backend Development",
  "userId": 25
}
```

Result:
- HTTP Status: 200 OK
- Resource ID: 1
- Updated title: Mastering Java Backend Development
- Updated userId: 25
- Original body field remained in the returned representation.

### Build Result

`BUILD SUCCESS`

Both requests executed successfully.

### Important Observation

JSONPlaceholder simulates resource updates. It returns updated representations but does not permanently modify its stored data.

## 9. Assessment Results

| Assessment | Result |
|---|---:|
| PUT implementation | Passed |
| PATCH implementation | Passed |
| Exercise D | 4/5 |
| Knowledge check | 8/8 |
| Quiz percentage | 100% |
| Maven build | BUILD SUCCESS |

## 10. Key Takeaways

- PUT replaces a resource representation.
- PATCH partially modifies a resource.
- PUT is idempotent according to HTTP semantics.
- PATCH is not necessarily idempotent.
- Java HttpClient uses `.method("PATCH", body)` for PATCH requests.
- `BodyPublishers.ofString()` prepares request body data.
- HTTP 200 OK indicates successful processing of these update requests.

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
- [ ] Lesson 11: Sending DELETE Requests
- [ ] Lesson 12: HTTP Headers and API Authentication
- [ ] Lesson 13: Handling HTTP Responses and Errors
- [ ] Lesson 14: Asynchronous HTTP Requests with sendAsync()
- [ ] Lesson 15: Build a Java External API Client

**Progress: 10/15 lessons completed (66.7%).**

## Next Lesson

Lesson 11: Sending DELETE Requests

We will learn how to delete existing resources using Java HttpClient and understand HTTP DELETE responses.