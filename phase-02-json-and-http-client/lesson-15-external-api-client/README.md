# Lesson 15: Build a Java External API Client

## Overview

In this lesson, I built a Java application that communicates with an external REST API, retrieves JSON data, and converts the responses into Java objects using Jackson.

The project uses Java's built-in `HttpClient` to send HTTP requests and Jackson's `ObjectMapper` to deserialize JSON responses.

The external API used for this project is JSONPlaceholder.

## Technologies Used

- Java 25
- Maven
- Java HttpClient
- Jackson Databind 2.20.1
- JSONPlaceholder REST API

## Learning Objectives

By completing this lesson, I learned how to:

- Build a reusable API client in Java.
- Send HTTP GET requests to external APIs.
- Retrieve JSON responses.
- Deserialize JSON into Java objects.
- Work with collections of Java objects.
- Retrieve individual resources using path parameters.
- Handle HTTP errors and communication exceptions.
- Organize API communication into a separate class.

## Project Structure

```text
lesson-15-external-api-client/
│
├── pom.xml
│
├── README.md
│
└── src/
    └── main/
        └── java/
            └── com/
                └── codewithkanye/
                    ├── ApiClient.java
                    ├── Main.java
                    └── Post.java
```

## 1. Post Model

The `Post` class represents the structure of a post returned by the API.

It contains:

- `userId`
- `id`
- `title`
- `body`

The class includes a no-argument constructor and getter methods, allowing Jackson to deserialize JSON responses into Java objects.

## 2. ApiClient Class

The `ApiClient` class handles communication with the external API.

It initializes:

- `HttpClient` for sending HTTP requests.
- `ObjectMapper` for JSON deserialization.
- `BASE_URL` for the JSONPlaceholder API address.

### Implemented Methods

**getAllPosts()**

Sends a GET request to:

`https://jsonplaceholder.typicode.com/posts`

Returns the response body as a JSON string.

**getAllPostsAsObjects()**

Calls `getAllPosts()` and converts the JSON array into a Java collection:

`List<Post>`

It uses Jackson's `TypeReference<List<Post>>() {}` to preserve the collection's generic type information during deserialization.

**getPostById(int postId)**

Retrieves an individual post using its ID.

For example:

`https://jsonplaceholder.typicode.com/posts/5`

The response is converted into a single Java object using:

`mapper.readValue(response.body(), Post.class)`

### HTTP Status Handling

The client checks whether the response status code is within the successful 2xx range.

If the request fails, it throws an `IOException` containing the HTTP status code.

## 3. Main Application

The `Main` class demonstrates how to use the API client.

The final practical test retrieves post ID 5 and displays:

- Post ID
- User ID
- Title
- Body

The application also handles:

- `IOException`
- `InterruptedException`

When a request is interrupted, the thread's interrupted status is restored using:

`Thread.currentThread().interrupt();`

## 4. API Endpoints

The project uses the following JSONPlaceholder endpoints:

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/posts` | Retrieve all posts |
| GET | `/posts/5` | Retrieve an individual post |

## 5. Practical Results

### Test 1: Retrieve All Posts

Successfully retrieved and displayed all 100 posts from JSONPlaceholder.

Result:
- 100 posts retrieved.
- JSON successfully deserialized into Java objects.
- Maven build successful.

### Test 2: Retrieve a Single Post

Successfully retrieved post ID 5.

Expected response details:

```text
Post ID: 5
User ID: 1
Title: nesciunt quas odio
```

The complete response body was also displayed successfully.

Result:

- API request successful.
- JSON deserialization successful.
- Correct post retrieved.
- Maven BUILD SUCCESS.

## 6. Important Concepts Learned

### HTTP Client

Java's `HttpClient` allows applications to communicate with external servers through HTTP.

### HTTP Request

`HttpRequest` defines the request URI, headers, and HTTP method.

### HTTP Response

`HttpResponse` provides the response status code and response body.

### JSON Deserialization

Deserialization converts JSON data into Java objects.

### ObjectMapper

Jackson's `ObjectMapper` handles JSON serialization and deserialization.

### Post.class

Specifies that Jackson should convert the JSON response into a single `Post` object.

### TypeReference

Allows Jackson to deserialize generic types such as `List<Post>`.

### Exception Handling

`IOException` and `InterruptedException` help handle communication failures and interrupted requests.

## 7. Running the Application

Open the terminal in the project directory.

Compile the project:

```bash
mvn clean compile
```

Run the application:

```bash
mvn exec:java "-Dexec.mainClass=com.codewithkanye.Main"
```

## 8. Final Assessment

Knowledge check: **3/3 (100%)**

Practical achievements:

- [x] Created a reusable Java API client.
- [x] Connected to an external REST API.
- [x] Retrieved all 100 posts.
- [x] Retrieved an individual post by ID.
- [x] Converted JSON into Java objects.
- [x] Used Jackson `ObjectMapper`.
- [x] Used `TypeReference` for generic collections.
- [x] Implemented HTTP status validation.
- [x] Handled communication exceptions.
- [x] Successfully compiled and ran the application.

## Conclusion

This project brought together the concepts learned throughout Phase 2.

I can now build Java applications that communicate with external REST APIs, retrieve JSON responses, convert them into Java objects, and handle common HTTP communication errors.

**Phase 2: JSON and Java HttpClient — COMPLETED.**

**Developer:** CodeWithKanye  
**Package:** `com.codewithkanye`  
**Java Version:** 25