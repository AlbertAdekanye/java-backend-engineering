# Lesson 12: HTTP Headers and API Authentication

## Overview

This lesson covers HTTP headers and API authentication using Java's built-in `HttpClient`.

HTTP headers provide additional information about HTTP communication. Authentication allows servers to verify the identity of clients making requests.

## Learning Objectives

- Understand HTTP headers.
- Use common HTTP headers.
- Add custom headers to Java HTTP requests.
- Understand API keys and Bearer tokens.
- Understand authentication and authorization.
- Protect API credentials using environment variables.

## 1. What Are HTTP Headers?

HTTP headers are additional pieces of information sent with HTTP requests and responses.

They provide metadata that helps clients and servers understand how to process communication.

Example:

```http
POST /api/users HTTP/1.1
Host: example.com
Content-Type: application/json
Accept: application/json
Authorization: Bearer your-token-here
```

## 2. Common HTTP Headers

| Header | Purpose |
|---|---|
| Content-Type | Describes the format of the request body |
| Accept | Specifies the response format the client prefers |
| Authorization | Sends credentials or authentication tokens |
| User-Agent | Identifies the client application |
| Cache-Control | Provides caching instructions |

### Content-Type vs Accept

- Content-Type describes the format of the data being sent.
- Accept specifies the response format the client prefers.

## 3. Sending Headers with Java HttpClient

The `.header()` method adds headers to an HTTP request.

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("https://example.com/api/users"))
        .header("Content-Type", "application/json")
        .header("Accept", "application/json")
        .GET()
        .build();
```

Multiple headers can be added by calling `.header()` repeatedly.

## 4. API Authentication

API authentication verifies the identity of a client making a request.

Common authentication approaches include:

### API Keys

Unique credentials issued to an application or developer.

```http
X-API-Key: abc123example
```

### Bearer Tokens

Credentials sent through the Authorization header.

```http
Authorization: Bearer your-access-token
```

### Basic Authentication

Sends a username and password encoded using Base64.

```http
Authorization: Basic dXNlcjpwYXNzd29yZA==
```

Base64 is encoding, not encryption. Basic authentication should only be used over HTTPS.

## 5. Authentication vs Authorization

| Concept | Meaning |
|---|---|
| Authentication | Who are you? |
| Authorization | What are you allowed to access? |

Authentication verifies identity, while authorization determines permissions.

## 6. Environment Variables

Real API credentials should not be hardcoded into source code or published on GitHub.

Java can read environment variables using:

```java
String token = System.getenv("API_TOKEN");
```

This retrieves the value of the environment variable named `API_TOKEN`.

## 7. Practical Project

**Project:** HTTP Headers Demo

**Test API:**

```text
https://httpbin.org/anything
```

The endpoint echoes request information, allowing custom headers to be inspected.

### Main.java

```java
package com.codewithkanye;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {

    public static void main(String[] args)
            throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                    "https://httpbin.org/anything"
                ))
                .header("Accept", "application/json")
                .header("User-Agent", "Java-Backend-Engineering")
                .header("X-Course", "Java Backend Engineering")
                .header("X-Developer", "Albert Adekanye")
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("========== HTTP HEADERS DEMO ==========");

        System.out.println("Status Code: " + response.statusCode());

        System.out.println("Response Headers:");
        response.headers().map().forEach((name, values) ->
                System.out.println(name + ": " + values)
        );

        System.out.println("\nResponse Body:");
        System.out.println(response.body());
    }
}
```

## 8. Practical Results

**HTTP Status:** 200 OK

**Build Result:** BUILD SUCCESS

The API successfully received and returned the following request headers:

```text
Accept: application/json
User-Agent: Java-Backend-Engineering
X-Course: Java Backend Engineering
X-Developer: Albert Adekanye
```

The JSON response included the headers under its `headers` property.

### Practical Tasks

- [x] Task A: Changed the User-Agent header.
- [x] Task B: Added the X-Course custom header.
- [x] Task C: Added the X-Developer custom header.
- [x] Confirmed the headers in the API response.
- [x] Successful Maven execution.

## 9. Assessment Results

### Written Assessment

Score: 7/7 (100%)

### Knowledge Check

Score: 8/8 (100%)

### Practical Assessment

Successful — HTTP 200 and BUILD SUCCESS.

## 10. Security Best Practices

1. Never publish API keys or access tokens on GitHub.
2. Avoid hardcoding real credentials in Java source files.
3. Use environment variables or a secrets manager.
4. Use HTTPS when sending credentials.
5. Never print tokens in application logs.
6. Remember that Base64 is encoding, not encryption.

## Key Takeaways

- HTTP headers provide metadata about HTTP communication.
- Content-Type describes the request body format.
- Accept specifies the preferred response format.
- Authorization carries credentials.
- Bearer tokens are commonly used for API authentication.
- Authentication verifies identity.
- Authorization determines permissions.
- Environment variables help protect credentials.

## Phase 2 Progress

- [x] Lesson 12: HTTP Headers and API Authentication

**Completed: 12/15 lessons (80%).**

## Next Lesson

**Lesson 13: Handling HTTP Responses and Errors**

We will learn how to handle HTTP status codes, detect failed requests, process API errors, and write more reliable Java HTTP clients.