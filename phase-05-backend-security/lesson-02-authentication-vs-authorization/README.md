

# Lesson 2: Authentication vs Authorization

## Overview

This lesson covered the difference between authentication and authorization in Spring Security.

## Learning Objectives

- Understand authentication and authorization.
- Understand how Spring Security processes authenticated users.
- Differentiate HTTP 401 and 403 responses.
- Understand the purpose of roles and permissions.
- Identify important Spring Security authentication components.

## Key Concepts

### Authentication
Verifies a user's identity.

Example: Logging in with a username and password.

### Authorization
Determines what an authenticated user is allowed to access or do.

Example: Only administrators can delete products.

### HTTP Status Codes

| Status | Meaning |
|---|---|
| 401 Unauthorized | Authentication is missing or invalid. |
| 403 Forbidden | User is authenticated but lacks permission. |

### Roles and Permissions

Examples of roles:
- `ROLE_USER`
- `ROLE_ADMIN`
- `ROLE_MANAGER`

Examples of permissions:
- `product:read`
- `product:create`
- `product:update`
- `product:delete`

## Knowledge Check

**Score: 5/5 (100%)**

All five questions answered correctly.

## Practical Exercise

| Scenario | Expected response |
|---|---|
| User is not authenticated | 401 Unauthorized |
| User is authenticated but lacks permission | 403 Forbidden |

Both answers were correct.

## Project Status

The existing Spring Boot application uses Spring Security's default configuration.

- Authentication is required to access protected endpoints.
- Default username: `user`.
- Generated password is displayed in the application terminal.
- Custom roles and authorization rules have not yet been configured.

## Next Lesson

**Lesson 3: Spring Security Configuration**

We will learn how to customize Spring Security instead of relying on its default configuration.

