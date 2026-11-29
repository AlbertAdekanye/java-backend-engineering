# Lesson 9: Sending POST Requests with JSON

## Overview

This lesson covers how to send HTTP POST requests using Java's built-in `HttpClient`. It demonstrates how to submit JSON data to an external REST API and process the server's response.

## Learning Objectives

- Understand HTTP POST requests.
- Understand HTTP request bodies.
- Understand the `Content-Type` header.
- Use `HttpRequest.BodyPublishers.ofString()`.
- Build and send POST requests using Java HttpClient.
- Understand HTTP 201 Created responses.
- Inspect API responses.

## Technologies Used

- Java 25
- Maven
- Java HttpClient
- JSON
- JSONPlaceholder API

## HTTP POST Requests

POST is an HTTP method commonly used to submit data to a server and create new resources.

Example endpoint:

`https://jsonplaceholder.typicode.com/posts`

Example JSON request body:

```json
{
  "title": "Learning Java",
  "body": "I am learning Java backend development",
  "userId": 1
}
```

## Important Concepts

### 1. Content-Type

```java
.header("Content-Type", "application/json")
```

Tells the server that the request body contains JSON data.

### 2. BodyPublishers.ofString()

```java
HttpRequest.BodyPublishers.ofString(json)
```

Creates a request body publisher from a Java String.

### 3. POST Method

```java
.POST(HttpRequest.BodyPublishers.ofString(json))
```

Specifies the HTTP POST method and supplies the request body.

### 4. HTTP 201 Created

HTTP 201 indicates that a resource was successfully created.

## Practical Implementation

The application:

1. Creates an HTTP Client.
2. Prepares JSON data.
3. Builds a POST request.
4. Adds the Content-Type header.
5. Sends the request to JSONPlaceholder.
6. Reads and displays the server response.

### Sample Code

```java
HttpClient client = HttpClient.newHttpClient();

String json = """
        {
            "title": "Learning Java",
            "body": "I am learning Java backend development",
            "userId": 1
        }
        """;

HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(
            "https://jsonplaceholder.typicode.com/posts"
        ))
        .header("Content-Type", "application/json")
        .POST(HttpRequest.BodyPublishers.ofString(json))
        .build();

HttpResponse<String> response = client.send(
        request,
        HttpResponse.BodyHandlers.ofString()
);

System.out.println("Status Code: " + response.statusCode());
System.out.println("Response Body: " + response.body());
```

## Practical Assessment

Successfully submitted two POST requests.

### Request 1

```json
{
  "title": "Java Backend Engineering",
  "body": "Building REST APIs with Java and Spring Boot",
  "userId": 5
}
```

Result:
- Status Code: 201
- Generated ID: 101
- Response Length: 127 characters

### Request 2

```json
{
  "title": "CodeWithKanye Backend Journey",
  "body": "Building REST APIs with Java and Spring Boot",
  "userId": 10
}
```

Result:
- Status Code: 201
- Generated ID: 101
- Response Length: 133 characters

### Important Observation

JSONPlaceholder simulates resource creation. It returns a successful response but does not permanently save newly created posts.

## Assessment Results

| Assessment | Score |
|---|---:|
| Practical implementation | Passed |
| Exercise D | 4/4 |
| Knowledge check | 7/8 |
| Quiz percentage | 87.5% |

## Key Takeaways

- POST requests submit data to a server.
- JSON is commonly used as the request body format.
- Content-Type identifies the format of the submitted data.
- BodyPublishers.ofString() prepares a String as the request body.
- HTTP 201 means Created.
- JSONPlaceholder is useful for testing API requests.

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
- [ ] Lesson 10: Sending PUT and PATCH Requests
- [ ] Lesson 11: Sending DELETE Requests
- [ ] Lesson 12: HTTP Headers and API Authentication
- [ ] Lesson 13: Handling HTTP Responses and Errors
- [ ] Lesson 14: Asynchronous HTTP Requests with sendAsync()
- [ ] Lesson 15: Build a Java External API Client

**Progress: 9/15 lessons completed (60%).**

## Next Lesson

Lesson 10: Sending PUT and PATCH Requests

We will learn how to update existing resources using HTTP PUT and PATCH methods.