# Lesson 7: Login and Authentication

## Overview

In this lesson, I implemented a login and authentication system using Spring Boot and Spring Security.

Registered users can authenticate using their username and password.

## Learning Objectives

- Understand Spring Security authentication components.
- Implement a custom `UserDetailsService`.
- Configure an `AuthenticationManager`.
- Create login request and response DTOs.
- Authenticate users against database records.
- Verify passwords using BCrypt.
- Handle failed authentication attempts securely.

## Project Structure

```text
src/main/java/com/codewithkanye/
├── config/
│   └── SecurityConfig.java
├── controller/
│   └── AuthController.java
├── dto/
│   ├── LoginRequest.java
│   ├── LoginResponse.java
│   ├── RegisterRequest.java
│   └── RegisterResponse.java
├── exception/
│   └── GlobalExceptionHandler.java
├── model/
│   └── AppUser.java
├── repository/
│   └── UserRepository.java
└── service/
    ├── AuthService.java
    └── CustomUserDetailsService.java
```

## Spring Security Components

### 1. UserDetailsService

Loads registered user information from the database using a username.

### 2. AuthenticationManager

Coordinates the authentication process and delegates credential verification.

### 3. UsernamePasswordAuthenticationToken

Packages the username and password supplied during login.

### 4. PasswordEncoder

Verifies the submitted password against the stored BCrypt hash.

## Login Endpoint

**Method:** POST

**URL:** `/api/auth/login`

**Full URL:** `http://localhost:8081/api/auth/login`

### Request Body

```json
{
    "username": "albert",
    "password": "Albert@123"
}
```

### Successful Response

**HTTP Status:** `200 OK`

```json
{
    "username": "albert",
    "message": "Login successful"
}
```

## Authentication Flow

1. User submits their username and password.
2. AuthenticationManager receives the authentication request.
3. CustomUserDetailsService retrieves the user from the database.
4. Spring Security verifies the submitted password against the stored BCrypt hash.
5. Authentication succeeds or fails.
6. The API returns the appropriate response.

## Error Handling

| Scenario | HTTP Status |
|---|---|
| Successful login | 200 OK |
| Incorrect password | 401 Unauthorized |
| Unknown username | 401 Unauthorized |

### Failed Login Response

```json
{
    "status": 401,
    "error": "Unauthorized",
    "message": "Invalid username or password"
}
```

The same error message is returned for unknown usernames and incorrect passwords to avoid revealing whether an account exists.

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring Security
- Spring Data JPA
- Hibernate
- H2 Database
- BCrypt
- Jakarta Bean Validation
- Maven
- Postman

## Practical Verification

- [x] CustomUserDetailsService created.
- [x] AuthenticationManager configured.
- [x] LoginRequest DTO created.
- [x] LoginResponse DTO created.
- [x] Login method implemented in AuthService.
- [x] POST /api/auth/login implemented.
- [x] Correct credentials successfully authenticate.
- [x] Incorrect password returns 401.
- [x] Unknown username returns 401.
- [x] Authentication errors return consistent messages.

## Key Takeaways

1. UserDetailsService loads user information for authentication.
2. AuthenticationManager coordinates authentication.
3. PasswordEncoder verifies stored password hashes.
4. Authentication failures should return appropriate HTTP status codes.
5. Generic login errors help prevent username enumeration.

## Lesson Status

**Completed**

Next: Lesson 8 — JWT Fundamentals.