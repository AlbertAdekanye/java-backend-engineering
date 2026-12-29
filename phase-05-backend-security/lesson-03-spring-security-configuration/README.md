

# Lesson 3: Spring Security Configuration

## Overview

This lesson covered how to replace Spring Security's default configuration with a custom `SecurityFilterChain`.

## Learning Objectives

- Understand Spring Security configuration.
- Understand `SecurityFilterChain`.
- Configure HTTP Basic authentication.
- Protect REST API endpoints.
- Disable the default login form.

## Implementation

Created:

`src/main/java/com/codewithkanye/config/SecurityConfig.java`

### Configuration

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults())
            .formLogin(form -> form.disable());

        return http.build();
    }
}
```

## Key Concepts

| Component | Purpose |
|---|---|
| `@Configuration` | Defines a configuration class |
| `@EnableWebSecurity` | Enables web security support |
| `@Bean` | Registers an object with Spring |
| `HttpSecurity` | Configures HTTP security |
| `SecurityFilterChain` | Defines security rules |
| `httpBasic()` | Enables HTTP Basic authentication |
| `authenticated()` | Requires authentication |

## Testing

| Test | Expected result | Status |
|---|---|---|
| No credentials | 401 Unauthorized | Passed |
| Valid credentials | 200 OK | Passed |

## Knowledge Check

Score: **5/5 (100%)**

All five questions answered correctly.

## Practical Assessment

- [x] Custom security configuration created.
- [x] Maven compilation successful.
- [x] Application started successfully.
- [x] Authentication tested without credentials.
- [x] Authentication tested with credentials.
- [x] Product API returned JSON successfully.

## Important Note

The application still uses Spring Security's generated default user.

Custom user registration, password hashing, JWT authentication, and role-based access control have not yet been implemented.

## Next Lesson

**Lesson 4: Password Hashing with BCrypt**

We will learn how to securely hash passwords instead of storing plain-text passwords.

