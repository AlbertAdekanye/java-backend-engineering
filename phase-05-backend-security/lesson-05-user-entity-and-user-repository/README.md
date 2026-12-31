# Lesson 5: User Entity and User Repository

## Overview

This lesson introduced database-backed user management using Spring Data JPA.

The goal was to create a user entity, build a repository for database operations, and verify that users can be saved and retrieved.

## 1. AppUser Entity

File: `src/main/java/com/codewithkanye/model/AppUser.java`

Created an `AppUser` entity mapped to the `app_users` database table.

Fields:
- `id` — Automatically generated primary key.
- `username` — Required and unique.
- `email` — Required and unique.
- `password` — Required; stores the encoded password.
- `role` — Defaults to `USER`.

## 2. UserRepository

File: `src/main/java/com/codewithkanye/repository/UserRepository.java`

Extended `JpaRepository<AppUser, Long>`.

Custom methods:
- `findByUsername(String username)`
- `findByEmail(String email)`
- `existsByUsername(String username)`
- `existsByEmail(String email)`

Spring Data JPA generates the implementations automatically.

## 3. Database Verification

Used the H2 Console to inspect the `APP_USERS` table.

Verified the table using:

```sql
SHOW TABLES;
SELECT * FROM APP_USERS;
```

The table was initially empty because registration had not yet been implemented.

## 4. Repository Testing

Created `UserRepositoryTest.java`.

Verified:
- User persistence.
- Automatic ID generation.
- Finding a user by username.
- Default role assignment.
- Password encoding and matching.

Test command:

```bash
mvn test
```

Result: BUILD SUCCESS.

## 5. Knowledge Check

Score: 4/5 (80%).

## Key Concepts Learned

- JPA entities and database mapping.
- Primary keys and generated IDs.
- Spring Data JPA repositories.
- Derived query methods.
- Optional values.
- Unique database constraints.
- Password encoding.

## Next Lesson

**Lesson 6: User Registration**

We will build a registration endpoint that accepts user details, checks for duplicate usernames and emails, hashes passwords, and saves new users to the database.