

# Lesson 4: Password Hashing with BCrypt

## Overview

Learned how to securely hash passwords using BCrypt and Spring Security's `PasswordEncoder`.

## Learning Objectives

- Understand password hashing.
- Understand BCrypt and random salts.
- Configure `BCryptPasswordEncoder`.
- Hash passwords using `encode()`.
- Verify passwords using `matches()`.

## Implementation

Created:

`src/main/java/com/codewithkanye/config/PasswordConfig.java`

```java
@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```

## Important Methods

| Method | Purpose |
|---|---|
| `encode()` | Hashes a plain-text password |
| `matches()` | Verifies a password against a stored hash |

## Testing

Created a test for BCrypt password hashing and verification.

Test results:

- Tests run: 2
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS

## Security Principles

- Never store plain-text passwords.
- Never attempt to decode BCrypt hashes.
- Use `matches()` to verify passwords.
- BCrypt uses random salts.
- Hashing the same password can produce different hashes.

## Knowledge Check

Score: **5/5 (100%)**

## Practical Assessment

- [x] Created PasswordConfig.
- [x] Configured PasswordEncoder.
- [x] Tested password hashing.
- [x] Verified valid passwords.
- [x] Rejected invalid passwords.
- [x] Maven tests passed.

## Next Lesson

**Lesson 5: User Entity and User Repository**

We will create a User entity and repository so our application can store registered users in the database.

