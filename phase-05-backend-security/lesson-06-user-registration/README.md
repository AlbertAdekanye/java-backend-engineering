# Lesson 6: User Registration

## Overview

In this lesson, I implemented a user registration system using Spring Boot, Spring Security, Spring Data JPA, and BCrypt password hashing.

The application allows new users to create accounts through a REST API.

## Learning Objectives

- Create registration request and response DTOs.
- Validate incoming registration data.
- Prevent duplicate usernames and email addresses.
- Hash passwords using BCrypt.
- Save registered users to an H2 database.
- Return appropriate HTTP status codes.
- Handle registration errors using a global exception handler.

## Project Structure

```text
src/main/java/com/codewithkanye/
├── config/
│   └── SecurityConfig.java
├── controller/
│   └── AuthController.java
├── dto/
│   ├── RegisterRequest.java
│   └── RegisterResponse.java
├── exception/
│   └── GlobalExceptionHandler.java
├── model/
│   └── AppUser.java
├── repository/
│   └── UserRepository.java
└── service/
    └── AuthService.java
```

## Registration Endpoint

**Method:** POST

**URL:** `/api/auth/register`

**Full URL:** `http://localhost:8081/api/auth/register`

### Request Body

```json
{
    "username": "albert",
    "email": "albert@example.com",
    "password": "Albert@123"
}
```

### Successful Response

**HTTP Status:** `201 Created`

```json
{
    "id": 2,
    "username": "albert",
    "email": "albert@example.com",
    "role": "USER",
    "message": "Registration successful"
}
```

The response does not expose the user's password.

## Validation Rules

| Field | Validation |
|---|---|
| Username | Required, 3–30 characters |
| Email | Required, valid email format |
| Password | Required, 8–100 characters |

## Error Handling

| Scenario | HTTP Status |
|---|---|
| Successful registration | 201 Created |
| Invalid request data | 400 Bad Request |
| Duplicate username | 409 Conflict |
| Duplicate email | 409 Conflict |

### Duplicate Username Example

```json
{
    "status": 409,
    "message": "Username is already taken",
    "error": "Conflict"
}
```

### Duplicate Email Example

```json
{
    "status": 409,
    "message": "Email is already registered",
    "error": "Conflict"
}
```

## Password Security

Passwords are hashed using Spring Security's `PasswordEncoder`.

The application uses `PasswordEncoderFactories.createDelegatingPasswordEncoder()`.

The stored password begins with `{bcrypt}`, confirming that BCrypt hashing is being used.

Passwords are never stored or returned as plain text.

## Security Configuration

The registration endpoint is configured with `permitAll()` so that new users can register without authenticating first.

The H2 console is also permitted for development purposes.

## Database Verification

To inspect registered users in the H2 Console:

```sql
SELECT ID, USERNAME, EMAIL, PASSWORD, ROLE
FROM APP_USERS;
```

Verify that the password column contains a BCrypt hash rather than the original password.

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring Security
- Spring Data JPA
- Hibernate
- H2 Database
- Jakarta Bean Validation
- Maven
- Postman

## Practical Verification

- [x] Registration returns `201 Created`.
- [x] Duplicate usernames are rejected.
- [x] Duplicate email addresses are rejected.
- [x] Invalid registration data is rejected.
- [x] Passwords are hashed before storage.
- [x] Passwords are excluded from registration responses.
- [x] Global exception handling returns meaningful errors.

## Key Takeaways

1. DTOs separate API request and response data from database entities.
2. `@Valid` triggers request validation.
3. `PasswordEncoder.encode()` hashes passwords.
4. Duplicate checks help prevent duplicate accounts.
5. `201 Created` indicates successful resource creation.
6. `permitAll()` allows unauthenticated users to access registration.

## Lesson Status

**Completed**

Next: Lesson 7 — Login and Authentication.