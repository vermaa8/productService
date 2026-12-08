# Product Service

A Spring Boot REST application for product and user management, developed as an applied software project for Scaler Neovarsity - Woolf.

**Student:** Ashish Verma  
**Scaler Mentee Email:** ashish.verma1985@gmail.com  
**Supervisor:** Naman Bhalla  
**Project Repository:** https://github.com/vermaa8/productService

## Features

- Product CRUD-style operations
- Category and product relationships
- User signup, login, and logout flows
- Token-based user session persistence
- BCrypt password hashing
- Centralized REST exception handling
- PostgreSQL persistence for production
- H2 in-memory database for tests

## Technology Stack

- Java 17
- Spring Boot 3.5.3
- Spring Web and Spring Data JPA
- Spring Security
- PostgreSQL
- H2 test database
- Maven
- JUnit 5 and Mockito

## Project Structure

```text
src/main/java/com/scaler/capstone/productservice/ProductService/
├── configuration/
├── controller/
├── controlleradvice/
├── dtos/
├── exceptions/
├── models/
├── repositories/
└── service/
src/main/resources/
src/test/java/
src/test/resources/
```

## Prerequisites

- JDK 17
- Maven 3.9+ or the included Maven Wrapper
- PostgreSQL (for production-style runs)

## PostgreSQL Configuration

Set database environment variables before running the application:

```bash
export DB_URL='jdbc:postgresql://localhost:5433/product'
export DB_USERNAME='postgres'
export DB_PASSWORD='<your-password>'
```

Then run:

```bash
./mvnw spring-boot:run
```

The wrapper is also available as `mvnw.cmd` on Windows.

## Running Tests

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v17)
./mvnw test
```

Tests use `src/test/resources/application-test.properties` and an H2 in-memory database.

## Main API Routes

| Method | Route | Purpose |
|---|---|---|
| GET | `/product/{id}` | Fetch a product |
| GET | `/product` | List products |
| POST | `/product` | Create a product |
| PATCH | `/product/{id}` | Partially update a product |
| POST | `/signup` | Register a user |
| POST | `/login` | Authenticate a user |
| POST | `/logout` | Revoke a user token |

Exact controller mappings may evolve; use the source controllers as the authoritative API contract.

## Submission Artifacts

The `submission/` directory contains the submission README copy and generated PDF/ZIP artifacts, where present.
