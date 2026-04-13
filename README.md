# Investment Tracker POC

A Spring Boot POC application for tracking investments across portfolios.

## Tech Stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 3.3.5 |
| Language | Java 21 |
| Build Tool | Maven |
| Database | PostgreSQL (prod) / H2 (test) |
| ORM | Spring Data JPA + Hibernate |
| Migrations | Flyway |
| Security | Spring Security + JWT (JJWT 0.12.x) |
| Validation | Jakarta Bean Validation |
| Mapping | MapStruct |
| Caching | Spring Cache + Caffeine |
| HTTP Client | Spring WebFlux (WebClient) |
| API Docs | SpringDoc OpenAPI (Swagger UI) |
| Monitoring | Spring Actuator |
| Testing | JUnit 5, Mockito, Testcontainers |
| Dev Tools | Spring DevTools, Lombok |

## Getting Started

### Prerequisites
- Java 21+
- Maven 3.9+
- Docker (for Testcontainers / PostgreSQL)

### Run locally

```bash
# Start PostgreSQL via Docker
docker run -d --name investment-db \
  -e POSTGRES_DB=investment_tracker \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 postgres:16

# Run the app
./mvnw spring-boot:run
```

### API Docs
Visit `http://localhost:8080/api/swagger-ui.html` after starting the app.

### Run Tests
```bash
./mvnw test
```

## Project Structure

```
src/
├── main/
│   ├── java/com/investmenttracker/
│   │   └── InvestmentTrackerPocApplication.java
│   └── resources/
│       ├── application.yml
│       ├── application-test.yml
│       └── db/migration/
│           └── V1__init_schema.sql
└── test/
    └── java/com/investmenttracker/
        └── InvestmentTrackerPocApplicationTests.java
```
