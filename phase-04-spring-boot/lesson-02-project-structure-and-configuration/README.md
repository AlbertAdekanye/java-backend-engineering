# Lesson 2: Spring Boot Project Structure and Configuration

## Overview

This lesson covers the structure of a Spring Boot project, Maven configuration, starter dependencies, and application configuration using YAML.

I also changed the embedded server port and successfully tested my existing REST endpoints.

## Learning Objectives

- Understand the standard Spring Boot project structure.
- Understand the purpose of `pom.xml`.
- Identify Maven project coordinates.
- Understand Spring Boot starter dependencies.
- Configure a Spring Boot application using YAML.
- Change the embedded server port.
- Understand the difference between application code and configuration.

## 1. Spring Boot Project Structure

```text
spring-boot-demo/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── codewithkanye/
│   │   │           ├── SpringBootDemoApplication.java
│   │   │           └── HelloController.java
│   │   │
│   │   └── resources/
│   │       └── application.yml
│   │
│   └── test/
│       └── java/
│
├── mvnw
├── mvnw.cmd
├── pom.xml
└── target/
```

### Important folders and files

| File or folder | Purpose |
|---|---|
| `src/main/java` | Main Java application source code |
| `src/main/resources` | Configuration and resource files |
| `application.yml` | Application configuration |
| `src/test/java` | Automated tests |
| `pom.xml` | Maven project configuration and dependencies |
| `mvnw` | Maven Wrapper for Linux/macOS |
| `mvnw.cmd` | Maven Wrapper for Windows |
| `target/` | Generated build output |

## 2. Understanding pom.xml

Maven uses `pom.xml` to manage project configuration and dependencies.

My project configuration includes:

```xml
<groupId>com.codewithkanye</groupId>
<artifactId>spring-boot-demo</artifactId>
<version>0.0.1-SNAPSHOT</version>
```

Java configuration:

```xml
<java.version>25</java.version>
```

Spring Boot parent:

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>4.2.1</version>
    <relativePath/>
</parent>
```

The Spring Boot parent provides dependency management and useful Maven defaults.

## 3. Spring Boot Dependencies

Dependencies provide external libraries and frameworks required by an application.

My generated project uses:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webmvc</artifactId>
</dependency>
```

It also includes:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webmvc-test</artifactId>
    <scope>test</scope>
</dependency>
```

### Important Spring Boot starters

| Starter | Purpose |
|---|---|
| `spring-boot-starter-webmvc` | Build Spring MVC web applications and REST APIs |
| `spring-boot-starter-data-jpa` | Database integration using JPA |
| `spring-boot-starter-validation` | Request validation |
| `spring-boot-starter-security` | Authentication and authorization |
| `spring-boot-starter-test` | Automated testing |

## 4. Understanding application.yml

Spring Boot uses `application.yml` to configure application behavior.

My configuration:

```yaml
spring:
  application:
    name: codewithkanye-api

server:
  port: 8081
```

### Application name

```yaml
spring:
  application:
    name: codewithkanye-api
```

Defines the application's name.

### Server port

```yaml
server:
  port: 8081
```

Changes the embedded web server port from the default 8080 to 8081.

## 5. YAML Indentation

YAML uses indentation to represent nested configuration.

Correct:

```yaml
server:
  port: 8081
```

Important rules:

- Use consistent spaces.
- Two spaces are commonly used for indentation.
- Avoid tabs for indentation.
- Keep nested properties correctly aligned.

## 6. application.properties vs application.yml

Properties format:

```properties
spring.application.name=codewithkanye-api
server.port=8081
```

YAML format:

```yaml
spring:
  application:
    name: codewithkanye-api

server:
  port: 8081
```

Both formats configure Spring Boot applications.

## 7. Running the Application

Command:

```powershell
mvn spring-boot:run
```

The embedded Tomcat server runs on port 8081 after the configuration change.

Test endpoints:

```text
http://localhost:8081/hello
http://localhost:8081/about
```

Expected responses:

```text
Hello from CodeWithKanye Spring Boot!
```

```text
I am learning Java Backend Engineering with Spring Boot!
```

Both endpoints worked successfully.

## 8. Configuration vs Java Code

Java code defines application behavior, while configuration files control application settings.

For example:

- `HelloController.java` defines HTTP endpoints.
- `application.yml` configures the server port and application name.
- `pom.xml` manages project dependencies and build configuration.

## Practical Assessment

- Inspected the Spring Boot project structure.
- Identified Maven project coordinates.
- Identified Java version 25.
- Identified Spring Boot dependencies.
- Configured application name.
- Changed server port to 8081.
- Successfully tested both REST endpoints.

Status: Passed.

## Knowledge Check

Score: 6/6 (100%).

All six questions answered correctly.

## Key Takeaways

- `pom.xml` manages Maven dependencies and project settings.
- `src/main/java` contains application source code.
- `src/main/resources` contains configuration files.
- Spring Boot starters simplify dependency management.
- `application.yml` controls application configuration.
- `server.port` changes the embedded server port.
- YAML relies on consistent indentation.

## Completion Status

Phase 4: Spring Boot

Lesson 2: Completed.

Next lesson: Lesson 3 — Building REST Controllers.
