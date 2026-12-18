# Lesson 1: Introduction to Spring Boot

## Overview

This lesson introduces Spring and Spring Boot, explains how Spring Boot simplifies Java backend development, and covers the structure of a basic Spring Boot REST application.

I also created and tested my first Spring Boot REST endpoints.

## Learning Objectives

- Understand Spring and Spring Boot.
- Explain the benefits of Spring Boot.
- Understand Spring Boot auto-configuration.
- Understand embedded web servers.
- Create a basic REST controller.
- Map HTTP GET requests to Java methods.
- Run a Spring Boot application using Maven.

## 1. What is Spring?

Spring is a Java framework that provides infrastructure for building applications, including web applications and backend services.

It helps developers manage application components, dependencies, configuration and other common tasks.

## 2. What is Spring Boot?

Spring Boot simplifies the development of Spring applications.

Key features:

- Auto-configuration.
- Starter dependencies.
- Embedded web servers.
- Production-ready capabilities.

## 3. Spring vs Spring Boot

Spring is the underlying application framework, while Spring Boot makes it easier to configure, build and run Spring applications.

## 4. Spring Boot Project Configuration

Project settings:

| Setting | Value |
|---|---|
| Project | Maven |
| Language | Java |
| Group | com.codewithkanye |
| Artifact | spring-boot-demo |
| Package | com.codewithkanye |
| Packaging | Jar |
| Java | 25 |
| Configuration | YAML |
| Dependency | Spring Web |

## 5. Main Application Class

File: `SpringBootDemoApplication.java`

```java
package com.codewithkanye;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            SpringBootDemoApplication.class,
            args
        );
    }
}
```

### Important concepts

- `@SpringBootApplication` marks the main Spring Boot application class.
- `SpringApplication.run()` starts the application.
- Spring Boot starts an embedded web server when the web dependency is configured.

## 6. Creating a REST Controller

File: `HelloController.java`

```java
package com.codewithkanye;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from CodeWithKanye Spring Boot!";
    }

    @GetMapping("/about")
    public String about() {
        return "I am learning Java Backend Engineering with Spring Boot!";
    }
}
```

### Important annotations

| Annotation | Purpose |
|---|---|
| `@RestController` | Marks a class as a REST controller. |
| `@GetMapping` | Maps an HTTP GET request to a method. |

## 7. Running the Application

Start the application from the directory containing `pom.xml`:

```powershell
mvn spring-boot:run
```

The embedded Tomcat server runs on port 8080 by default.

Test the endpoints:

```text
http://localhost:8080/hello
http://localhost:8080/about
```

Expected responses:

```text
Hello from CodeWithKanye Spring Boot!
```

```text
I am learning Java Backend Engineering with Spring Boot!
```

## 8. Restarting the Application

When code changes are not automatically detected, stop the running application with `Ctrl + C` and start it again:

```powershell
mvn spring-boot:run
```

Spring Boot DevTools can automate application restarts during development. We will explore this later.

## Practical Assessment

- Generated the Spring Boot Maven project.
- Configured YAML.
- Added Spring Web.
- Created `HelloController.java`.
- Implemented `/hello`.
- Implemented `/about`.
- Successfully started and tested the application.

Status: Passed.

## Knowledge Check

Score: 5/5 (100%).

All five questions answered correctly.

## Key Takeaways

- Spring Boot simplifies Java backend development.
- Spring Web provides tools for building REST APIs.
- `@RestController` defines a REST controller.
- `@GetMapping` maps GET requests.
- `SpringApplication.run()` starts the application.
- Embedded Tomcat handles HTTP requests.

## Completion Status

Phase 4: Spring Boot

Lesson 1: Completed.

Next lesson: Lesson 2 — Spring Boot Project Structure and Configuration.
