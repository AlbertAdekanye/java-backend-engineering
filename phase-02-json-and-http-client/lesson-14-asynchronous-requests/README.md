# Lesson 14: Asynchronous HTTP Requests with Java

## Overview

This lesson introduces asynchronous HTTP communication using Java's built-in `HttpClient`.

Unlike synchronous requests, which block the calling thread while waiting for a server response, asynchronous requests allow the application to continue doing other work while the request is being processed.

## Technologies

- Java 25
- Maven
- Java HttpClient
- CompletableFuture
- HTTP and REST APIs

## Learning Objectives

- Understand synchronous and asynchronous HTTP requests.
- Understand the purpose of `sendAsync()`.
- Understand `CompletableFuture`.
- Use `thenApply()` to transform results.
- Use `thenAccept()` to consume results.
- Use `exceptionally()` to handle exceptional completion.
- Understand the purpose of `join()`.
- Distinguish HTTP error responses from Java exceptions.

## 1. Synchronous vs Asynchronous Requests

### Synchronous

A synchronous request waits for the server response before continuing.

```java
HttpResponse<String> response = client.send(
    request,
    HttpResponse.BodyHandlers.ofString()
);
```

The calling thread is blocked while waiting.

### Asynchronous

An asynchronous request returns immediately with a future representing the eventual result.

```java
CompletableFuture<HttpResponse<String>> future =
    client.sendAsync(
        request,
        HttpResponse.BodyHandlers.ofString()
    );
```

The application can continue doing other work while waiting.

## 2. CompletableFuture

`CompletableFuture` represents a result that may become available in the future.

Example:

```java
CompletableFuture<String> future =
    CompletableFuture.supplyAsync(() -> "Hello Java");
```

## 3. Asynchronous Callback Methods

### thenApply()

Transforms a successful result.

```java
.thenApply(response -> {
    return response.body();
})
```

### thenAccept()

Consumes a successful result without returning another value.

```java
.thenAccept(result -> {
    System.out.println(result);
})
```

### exceptionally()

Handles exceptional completion, such as connection failures.

```java
.exceptionally(error -> {
    System.out.println("Request failed: " + error.getMessage());
    return null;
})
```

**Important:** An HTTP 404 or 500 response does not automatically trigger `exceptionally()`. The HTTP exchange can complete normally. Inspect `response.statusCode()` to identify HTTP errors.

## 4. The join() Method

`join()` waits for a future to complete and retrieves its result.

```java
future.join();
```

It blocks the calling thread while waiting. It was used in this lesson to keep the demonstration running until the asynchronous callbacks finished.

## 5. Practical Project

### Project folder

`lesson-14-asynchronous-http-requests`

### Main.java

The practical application used:

- `HttpClient.newHttpClient()`
- `HttpRequest.newBuilder()`
- `client.sendAsync()`
- `thenApply()`
- `thenAccept()`
- `exceptionally()`
- `future.join()`

### API endpoint

`https://httpbin.org/get?lesson=14&developer=CodeWithKanye`

JSONPlaceholder was initially unavailable from the development network, so httpbin.org was used successfully for the practical.

### Observed output

```text
HTTP request has been sent.
Main thread can continue doing other work.

========== API RESPONSE ==========
Status Code: 200
Request successful!
```

The response included:

- developer: CodeWithKanye
- lesson: 14
- method: GET

## 6. Error Handling Exercise

Test endpoint:

`https://httpbin.org/status/500`

Expected behaviour:

- The server returns HTTP 500.
- The asynchronous HTTP exchange completes normally.
- `thenApply()` can inspect the status code.
- `thenAccept()` can consume the resulting message.
- `exceptionally()` does not run simply because the HTTP status is 500.

A connection failure, such as `ConnectException`, is an example of exceptional completion.

## 7. Assessment Results

| Assessment | Result |
|---|---:|
| Exercise A: Asynchronous GET request | Passed |
| Exercise B: Callback methods | 3/3 |
| Exercise C: HTTP 500 handling | 1/3 |
| Retry quiz | 8/8 (100%) |

The retry quiz confirmed understanding of the asynchronous request lifecycle and error handling.

## 8. Key Takeaways

- `send()` is synchronous and blocks while waiting.
- `sendAsync()` is asynchronous and returns a `CompletableFuture`.
- `thenApply()` transforms a result.
- `thenAccept()` consumes a result.
- `exceptionally()` handles exceptional completion.
- HTTP error status codes must be checked separately.
- `join()` waits for completion and retrieves the result.
- `ConnectException` generally indicates a connection problem.

## Lesson Status

**Completed**

Phase 2 progress: 14/15 lessons.

## Next Lesson

**Lesson 15: Build a Java External API Client**

The final lesson of Phase 2 will combine the concepts learned throughout this phase into a practical Java application that communicates with an external API.