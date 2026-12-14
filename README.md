# Java & Quarkus Learning Journey

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Quarkus](https://img.shields.io/badge/Quarkus-Framework-4695EB?style=for-the-badge&logo=quarkus&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Status](https://img.shields.io/badge/Status-In_Progress-yellow?style=for-the-badge)

## Overview

This repository documents my hands-on journey of learning Java and Quarkus, transitioning from a frontend engineering background toward backend and full-stack development.

The project focuses on building a reconciliation application from scratch while developing a strong understanding of Java fundamentals, backend architecture, REST APIs, database integration, concurrency, and software engineering best practices.

Rather than focusing solely on building features, this repository emphasizes understanding the reasoning behind technical decisions and their impact on real-world applications.

## Learning Objectives

- Strengthen Java programming fundamentals.
- Understand backend application architecture.
- Build RESTful APIs using Quarkus.
- Understand dependency injection and bean lifecycle.
- Design stateless and maintainable services.
- Understand concurrency, race conditions, and thread safety.
- Integrate PostgreSQL using Hibernate ORM.
- Process CSV and Excel files.
- Implement reconciliation business logic.
- Implement automated testing and deployment practices.

## Tech Stack

| Technology | Purpose | Status |
|---|---|---|
| Java 21 | Programming language | Active |
| Quarkus | Backend framework | Active |
| Maven | Build and dependency management | Active |
| Jakarta REST | REST API development | Active |
| Jakarta CDI | Dependency injection | Active |
| PostgreSQL | Database | Planned |
| Hibernate ORM / Panache | Database persistence | Planned |
| JUnit | Automated testing | Planned |
| Docker | Containerization | Planned |

## Learning Roadmap

- [x] Module 01 — Java & Quarkus Setup
- [x] Module 02 — REST API & DTO
- [x] Module 03 — Java Stream API
- [x] Module 04 — Service Layer & Dependency Injection
- [ ] Module 05 — Request & Response Validation
- [ ] Module 06 — PostgreSQL & Hibernate ORM
- [ ] Module 07 — CSV & Excel Processing
- [ ] Module 08 — Reconciliation Business Logic
- [ ] Module 09 — Exception Handling
- [ ] Module 10 — Testing & Deployment

## Project Structure

```text
src/
└── main/
    ├── java/
    │   └── com/
    │       └── galih/
    │           ├── dto/
    │           │   └── ReconciliationResponse.java
    │           ├── resource/
    │           │   └── ReconciliationResource.java
    │           └── service/
    │               └── ReconciliationService.java
    └── resources/
        └── application.properties
```

The application follows a layered architecture to maintain separation of concerns.

| Layer | Responsibility |
|---|---|
| Resource | Handle HTTP requests and responses |
| Service | Execute application and business logic |
| DTO | Define the structure of transferred data |
| Repository | Handle database operations (planned) |

## Application Architecture

```mermaid
flowchart TD
    A[Client] -->|HTTP Request| B[Resource Layer]
    B -->|Dependency Injection| C[Service Layer]
    C --> D[Filtering and Mapping]
    D --> E[Response DTO]
    E --> B
    B -->|HTTP Response| A
```

## Learning Journal

### Module 01 — Java & Quarkus Setup

**Status: Completed**

Topics covered:

- Java Development Kit and Java 21
- Quarkus project initialization
- Maven and dependency management
- IntelliJ IDEA development environment
- Running Quarkus in development mode
- Java package and class structure

### Module 02 — REST API & DTO

**Status: Completed**

Topics covered:

- REST API fundamentals
- HTTP GET requests
- Jakarta REST annotations
- Java records
- Data Transfer Objects
- JSON response serialization
- Java List collections

Implemented the initial reconciliation endpoint using dummy data.

### Module 03 — Java Stream API

**Status: Completed**

Topics covered:

- Java collections
- Stream creation
- Filtering using `filter()`
- Data transformation using `map()`
- Terminal operations using `toList()`
- Lazy evaluation
- Lambda expressions
- Case-insensitive file extension validation

Implemented file filtering to accept supported reconciliation file formats:

- `.xls`
- `.xlsx`
- `.csv`

Unsupported file formats are excluded from the reconciliation response.

### Module 04 — Service Layer & Dependency Injection

**Status: Completed**

Topics covered:

- Contexts and Dependency Injection (CDI)
- `@Inject`
- `@ApplicationScoped`
- `@RequestScoped`
- Bean lifecycle
- Separation of concerns
- Stateful and stateless services
- Instance variables and local variables
- Primitive types and object references
- The `final` keyword
- Mutable and immutable objects
- Race conditions and lost updates
- Thread safety fundamentals
- `AtomicInteger`

#### Dependency Injection

Refactored the reconciliation endpoint by moving application logic from the Resource layer into a dedicated Service layer.

```java
@Path("/reconciliation")
@Produces(MediaType.APPLICATION_JSON)
public class ReconciliationResource {

    @Inject
    ReconciliationService service;

    @GET
    public List<ReconciliationResponse> getReconciliations() {
        return service.getReconciliations();
    }
}
```

This approach allows CDI to manage service dependencies instead of manually creating service instances.

#### Bean Scope

| Scope | Lifecycle |
|---|---|
| `@ApplicationScoped` | Shared contextual instance throughout the application lifecycle |
| `@RequestScoped` | Separate contextual instance for each active request |

The reconciliation service uses `@ApplicationScoped` with a stateless design.

Request-specific data is processed through method parameters and local variables rather than mutable shared instance fields.

#### Concurrency and Thread Safety

Learned how concurrent requests can introduce race conditions when accessing shared mutable state.

```java
private int totalUpload = 0;

public int increment() {
    return ++totalUpload;
}
```

The increment operation is not atomic and may result in lost updates when executed concurrently.

An alternative for thread-safe in-memory counters is:

```java
private final AtomicInteger totalUpload =
    new AtomicInteger(0);

public int increment() {
    return totalUpload.incrementAndGet();
}
```

However, in-memory counters are not shared across multiple application instances and do not survive application restarts.

For persistent business data, database-backed storage will be introduced in a later module.

#### Object References and Final Variables

Learned that the `final` keyword prevents reassignment of a variable but does not necessarily make the referenced object immutable.

```java
final AtomicInteger counter = new AtomicInteger(0);

counter.incrementAndGet(); // Valid

// counter = new AtomicInteger(10);
// Compilation error
```

Also learned that local variables are isolated per method invocation, but the objects they reference may still be shared.

Thread safety depends on object ownership, mutability, and how shared data is accessed.

#### Architectural Decision

The reconciliation service currently uses:

- `@ApplicationScoped` for service lifecycle management.
- Stateless methods for reconciliation processing.
- Local variables for request-specific data.
- Unmodifiable collections for dummy input data.
- Dependency injection between application layers.

Database transactions, locking, and idempotency will be explored in later modules to address concurrency at the persistence and business-operation levels.

## API Documentation

### Get Reconciliation List

Returns reconciliation records containing supported file formats.

**Endpoint**

```http
GET /reconciliation
```

**Example Response**

```json
[
  {
    "reconId": "550e8400-e29b-41d4-a716-446655440000",
    "fileName": "mandiri.xls",
    "reconDate": "2026-12-14",
    "status": "completed",
    "uploadedBy": "Galih"
  }
]
```

The current implementation uses dummy data. Identifiers and dates are generated at runtime.

## Getting Started

### Prerequisites

- Java 21
- Git
- IntelliJ IDEA or another Java IDE

### Clone the Repository

```bash
git clone https://github.com/galihchips/java-quarkus-learning.git

cd java-quarkus-learning
```

### Run the Application

```bash
./mvnw quarkus:dev
```

The application will be available at:

```text
http://localhost:8080
```

### Test the API

```bash
curl http://localhost:8080/reconciliation
```

### Build the Application

```bash
./mvnw clean package
```

## Development Workflow

Each learning module follows a structured development process:

1. Learn the fundamental concepts.
2. Explain the concepts in my own words.
3. Implement the solution independently.
4. Review the implementation.
5. Validate the application behavior.
6. Document technical findings.
7. Commit and push the implementation.

## Learning Progress

| Date | Module | Achievement |
|---|---|---|
| December 10, 2026 | Module 01–03 | Project setup, REST API, DTO, Stream API |
| December 14, 2026 | Module 04 | Service layer, CDI, bean scopes, object references, and concurrency fundamentals |

## Upcoming Improvements

- Request body validation
- Custom validation rules
- PostgreSQL integration
- Entity and repository layers
- Database transactions
- File upload endpoints
- CSV and Excel parsing
- Settlement date extraction
- Reconciliation processing
- Idempotency and duplicate processing prevention
- Exception handling
- Unit and integration testing
- Docker and CI/CD

## Author

**Galih Wibisono**

Senior Frontend Engineer expanding into Backend and Full-Stack Engineering.

- GitHub: [galihchips](https://github.com/galihchips)

## Disclaimer

This repository is an independent educational project. All sample data is fictional and intended for learning purposes. It does not contain proprietary source code, production credentials, or confidential company data.

---

*Continuously learning, building, and improving — one module at a time.*