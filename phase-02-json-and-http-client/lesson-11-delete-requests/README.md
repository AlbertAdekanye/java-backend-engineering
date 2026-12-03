# Lesson 11: Sending DELETE Requests

## Overview

This lesson covers how to send HTTP DELETE requests using Java's built-in `HttpClient`.

DELETE requests are used to request the removal of a resource from a server.

## Learning Objectives

- Understand the HTTP DELETE method.
- Send DELETE requests using Java HttpClient.
- Understand HTTP status codes 200, 202, and 204.
- Inspect HTTP response bodies.
- Understand idempotency in HTTP.

## 1. What is HTTP DELETE?

DELETE is an HTTP method used to request the removal of a resource.

Example endpoint:

```text
https://jsonplaceholder.typicode.com/posts/1
```

Unlike POST, PUT, and PATCH, DELETE usually does not require a request body because the URL identifies the resource.

## 2. DELETE Request in Java

Java provides a `.DELETE()` method through `HttpRequest.Builder`.

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(
            "https://jsonplaceholder.typicode.com/posts/1"
        ))
        .DELETE()
        .build();
```

## 3. Sending the Request

```java
HttpResponse<String> response = client.send(
        request,
        HttpResponse.BodyHandlers.ofString()
);
```

## 4. HTTP DELETE Response Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request succeeded; response may contain a body |
| 202 Accepted | Request accepted for processing |
| 204 No Content | Request succeeded; no response body |

A 204 response must not contain a response body.

## 5. Idempotency

An HTTP method is idempotent when repeating the same request produces the same intended server state as performing it once.

DELETE is idempotent by HTTP semantics.

For example, requesting deletion of the same resource multiple times should leave that resource absent. The response status may differ between requests.

## 6. Practical Project

**Project:** Java DELETE Request

**Endpoint tested:**

- `/posts/1` (initial example)
- `/posts/10`
- `/posts/50`

**Java implementation:**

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
                    "https://jsonplaceholder.typicode.com/posts/1"
                ))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("========== DELETE REQUEST ==========");

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body());

        System.out.println(
                "Response Length: " + response.body().length()
        );
    }
}
```

**Commands used:**

```powershell
mvn clean compile
mvn exec:java "-Dexec.mainClass=com.codewithkanye.Main"
```

## 7. Practical Results

Both submitted test runs returned:

```text
Status Code: 200
Response Body: {}
Response Length: 2

BUILD SUCCESS
```

The API accepted the simulated DELETE requests.

**Important:** JSONPlaceholder simulates DELETE operations. It does not permanently remove the original resources from its database.

## 8. Assessment Results

### Practical Exercise
- [x] DELETE request executed successfully.
- [x] Tested different resource endpoints.
- [x] Inspected response status and body.
- [x] Maven build successful.

### Written Exercise
Score: 4/5

### Knowledge Check
Score: 8/8 (100%)

## Key Takeaways

- DELETE requests request the removal of resources.
- Java HttpClient supports `.DELETE()`.
- DELETE requests usually do not require a request body.
- 204 No Content means successful request with no response body.
- DELETE is idempotent.
- JSONPlaceholder simulates resource deletion.

## Phase 2 Progress

- [x] Lesson 11: Sending DELETE Requests

**Completed: 11/15 lessons (73.3%)**

## Next Lesson

**Lesson 12: HTTP Headers and API Authentication**

We will learn how to send custom HTTP headers, understand API keys and Bearer tokens, and authenticate requests to external APIs.