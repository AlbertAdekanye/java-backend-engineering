# Lesson 8: Sending GET Requests

## Overview

In this lesson, I learned how to send HTTP GET requests using Java's built-in HttpClient API to retrieve data from external REST APIs.

I practiced retrieving a single resource, retrieving multiple resources, retrieving user information, and examining the response body.

## Learning Objectives

By completing this lesson, I can:

- Explain the purpose of HTTP GET requests.
- Understand API endpoints.
- Retrieve a single resource using its ID.
- Retrieve multiple resources from an API.
- Retrieve user information.
- Read HTTP response status codes and bodies.
- Calculate the length of a response body.

## 1. What Is an HTTP GET Request?

A GET request is an HTTP method used to retrieve information from a server.

For example:

```http
GET https://api.example.com/products
```

This request asks the server to return product information.

GET requests are primarily used for retrieving data rather than creating, updating, or deleting resources.

## 2. Understanding API Endpoints

An endpoint is a URL through which an API provides access to a resource or operation.

Examples:

| Endpoint | Purpose |
|---|---|
| `/products` | Retrieve all products |
| `/products/1` | Retrieve product with ID 1 |
| `/users` | Retrieve all users |
| `/users/5` | Retrieve user with ID 5 |
| `/orders` | Retrieve all orders |

A collection endpoint typically returns multiple resources, while an endpoint containing a specific ID retrieves one resource.

## 3. Building GET Requests with Java

Java provides the HttpClient API through the `java.net.http` package.

### Importing the required classes

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
```

### Creating an HTTP Client

```java
HttpClient client = HttpClient.newHttpClient();
```

### Building a GET request

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(
            "https://jsonplaceholder.typicode.com/posts"
        ))
        .GET()
        .build();
```

Explanation:

- `newBuilder()` starts building the request.
- `URI.create()` converts a URI string into a URI object.
- `.GET()` specifies the GET HTTP method.
- `.build()` creates the final HTTP request.

### Sending the request

```java
HttpResponse<String> response = client.send(
        request,
        HttpResponse.BodyHandlers.ofString()
);
```

`client.send()` sends the request and waits for the response.

`BodyHandlers.ofString()` reads the response body as a Java String.

## 4. Retrieving a Single Resource

To retrieve post ID 10:

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(
            "https://jsonplaceholder.typicode.com/posts/10"
        ))
        .GET()
        .build();
```

The API returns a JSON object containing information about that post.

Example structure:

```json
{
  "userId": 1,
  "id": 10,
  "title": "Post title",
  "body": "Post content"
}
```

## 5. Retrieving Multiple Resources

To retrieve all posts:

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(
            "https://jsonplaceholder.typicode.com/posts"
        ))
        .GET()
        .build();
```

The API returns a JSON array containing multiple post objects.

Remember:

- `{}` represents a JSON object.
- `[]` represents a JSON array.

The JSONPlaceholder posts endpoint returned 100 posts during my practical exercise.

## 6. Retrieving User Information

To retrieve user ID 1:

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(
            "https://jsonplaceholder.typicode.com/users/1"
        ))
        .GET()
        .build();
```

The response contains user information, including:

- ID
- Name
- Username
- Email
- Address
- Phone
- Website
- Company

The response also demonstrates nested JSON objects, such as `address.geo` and `company`.

## 7. Reading the HTTP Response

```java
System.out.println("Status Code: " + response.statusCode());

System.out.println("Response Body:");
System.out.println(response.body());
```

Important methods:

| Method | Purpose |
|---|---|
| `response.statusCode()` | Returns the HTTP status code |
| `response.body()` | Returns the response body |

A status code of `200` means the request was successful.

### Checking Response Length

```java
System.out.println(
    "Response Length: " + response.body().length()
);
```

The `length()` method returns the number of characters in the response body.

It does not return the number of JSON objects or records.

## 8. Practical Project

### API Used

JSONPlaceholder:

https://jsonplaceholder.typicode.com/

Endpoints tested:

| Endpoint | Purpose |
|---|---|
| `/posts/10` | Retrieve post ID 10 |
| `/posts` | Retrieve all posts |
| `/users/1` | Retrieve user ID 1 |

### Maven Commands

Compile:

```powershell
mvn clean compile
```

Run:

```powershell
mvn exec:java "-Dexec.mainClass=com.codewithkanye.Main"
```

## 9. Practical Assessment Results

| Task | Result |
|---|---|
| Retrieve post ID 10 | Successful |
| Retrieve all posts | Successful |
| Retrieve user ID 1 | Successful |
| Print response body length | Successful |

### Observed Results

| Request | Status Code | Response Length |
|---|---:|---:|
| Post ID 10 | 200 | 217 |
| All posts | 200 | 27,520 |
| User ID 1 | 200 | 509 |

## 10. Knowledge Check Results

| Assessment | Score |
|---|---:|
| Multiple Choice Quiz | 7/8 |
| Percentage | 87.5% |
| Practical Assessment | Successful |

## 11. Key Takeaways

- GET requests retrieve information from servers.
- API endpoints identify the resources being requested.
- `/posts/10` retrieves one specific post.
- `/posts` retrieves a collection of posts.
- `/users/1` retrieves a specific user.
- `response.statusCode()` returns the HTTP status code.
- `response.body()` returns the response body.
- `response.body().length()` returns the number of characters in the response body.
- REST APIs commonly return JSON objects and arrays.

## 12. Progress Tracker

- [x] Understand HTTP GET requests.
- [x] Understand API endpoints.
- [x] Retrieve a single resource.
- [x] Retrieve multiple resources.
- [x] Retrieve user information.
- [x] Read HTTP response data.
- [x] Calculate response body length.
- [x] Complete practical exercises.
- [x] Pass the knowledge check.

## Next Lesson

**Lesson 9: Sending POST Requests with JSON**

In the next lesson, I will learn how to send data to external REST APIs using POST requests and JSON request bodies.