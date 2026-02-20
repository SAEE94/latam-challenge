
# LATAM Challenge API

LATAM Challenge API is a production-ready, extensible RESTful service built with **Spring Boot** and structured using **Hexagonal Architecture (Ports and Adapters)**.

This project follows clean architectural principles, multi-module Gradle configuration, and is fully Dockerized for local and production-ready environments.

---

## Table of Contents

- Overview
- Architecture
- Project Structure
- Design Principles
- How It Works
- Getting Started
- API Endpoints
- Example Requests & Responses
- Configuration
- Docker Support
- Testing
- Extending the Application
- Troubleshooting
- License

---

## Overview

This project demonstrates:

- Spring Boot backend development
- Hexagonal Architecture
- Clean separation of concerns
- Domain-driven structure
- Multi-module Gradle setup
- Docker and Docker Compose support

The business logic is completely isolated from infrastructure.

---

## Architecture

High-level flow:

HTTP Request  
→ Controller (Infrastructure)  
→ Use Case (Application)  
→ Domain (Business Logic + Ports)  
→ JPA Adapter (Persistence)

The domain does not depend on Spring or persistence frameworks.

---

## Project Structure

```
latam-challenge/
├── domain/              # Business logic and repository interfaces
├── application/         # Use cases and orchestration
├── infrastructure/      # REST controllers and configuration
├── jpa-adapter/         # JPA implementations of ports
├── Dockerfile
├── docker-compose.yml
├── build.gradle
└── settings.gradle
```

The following diagram illustrates the dependency flow between modules following Hexagonal Architecture principles:

## Package Diagram

![Package Diagram](docs/images/package-diagram.png)

---

## Design Principles

- Hexagonal Architecture (Ports & Adapters)
- Dependency Inversion Principle
- Use Case Pattern
- Repository Pattern
- Mapper Pattern
- Clean separation between layers

---

## How It Works

1. Controller receives HTTP request
2. Delegates to a Use Case
3. Use Case executes domain logic
4. Domain interacts with repository interfaces
5. JPA adapter implements persistence
6. Response returned as JSON

---

## Getting Started

### Prerequisites

- Java 17
- Docker (optional)
- Gradle (wrapper included)

### Build

```
./gradlew build
```

### Run

```
./gradlew bootRun
```

Application runs at:

http://localhost:8080

---

## API Endpoints

Base URL:

Swagger available at:
http://localhost:8080/swagger-ui/index.html

Api Base URL:
http://localhost:8080/api

| Method | Path                | Description |
|--------|--------------------|------------|
| POST   | /api/resources     | Create resource |
| GET    | /api/resources     | List resources |
| GET    | /api/resources/{id}| Get by ID |
| PUT    | /api/resources/{id}| Update resource |
| DELETE | /api/resources/{id}| Delete resource |

---

## Example Requests & Responses

### Create Resource

```
curl -X POST http://localhost:8080/api/resources -H "Content-Type: application/json" -d '{
  "username": "test",
  "email": "test@test.com",
  "role": "ADMIN",
  "firstName": "test",
  "lastName": "test",
  "active": true
}'
```

Response:

```
{
  "id": "fadbe00a-4985-45ed-837f-ae88b02a7590",
  "username": "test",
  "email": "test@test.com",
  "role": "ADMIN",
  "active": true
}
```

---

## Configuration

Main configuration:

src/main/resources/application.yml

Environment variables:

- SPRING_DATASOURCE_URL
- SPRING_DATASOURCE_USERNAME
- SPRING_DATASOURCE_PASSWORD
- SPRING_PROFILES_ACTIVE

---

## Docker Support

### Build

```
docker build -t latam-challenge .
```

### Run

```
docker run -p 8080:8080 latam-challenge
```

### Docker Compose (Recommended)

```
docker compose up --build
```

---

## Testing

Run tests:

```
./gradlew test
```

---

## Extending the Application

1. Add domain model
2. Define repository interface
3. Implement use case
4. Add controller
5. Implement JPA adapter

---

## Troubleshooting

- Ensure Java 17 is installed
- Verify database configuration
- Check port availability
- Rebuild Docker images after changes

---

## 👨‍💻 Developer Information

- **Name:** Silvio Esterilla
- **Role:** Full Stack Engineer
- **Email:** [silanger9@hotmail.com]
- **GitHub:** [github.com/SAEE94](https://github.com/SAEE94)
- **LinkedIn:** [linkedin.com/in/silvio-esterilla-elles](https://www.linkedin.com/in/silvio-esterilla-elles/)

---

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
