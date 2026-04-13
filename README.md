# 📈 Investment Tracker POC

A lightweight **Spring Boot** proof-of-concept for tracking stock investments across portfolios.  
Uses an **H2 in-memory database** — no external setup required, just run and go.

---

## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 3.3.5 |
| Language | Java 21 |
| Build Tool | Maven |
| Database | H2 (in-memory) |
| ORM | Spring Data JPA + Hibernate |
| Security | Spring Security (open for POC) + JJWT 0.12.x (ready for JWT) |
| Validation | Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@Positive`) |
| Mapping | MapStruct |
| Caching | Spring Cache + Caffeine |
| HTTP Client | Spring WebFlux (`WebClient`) |
| API Docs | SpringDoc OpenAPI — Swagger UI |
| Monitoring | Spring Actuator |
| Dev Tools | Lombok, Spring DevTools |
| Testing | JUnit 5, Mockito, Testcontainers |

---

## 🚀 Getting Started

### Prerequisites
- Java 21+
- Maven 3.9+

### Run locally

```bash
mvn spring-boot:run
```

That's it — H2 spins up in-memory automatically and seed data is loaded on startup.

### Run Tests

```bash
mvn test
```

---

## 🌐 API Endpoints

Base URL: `http://localhost:8080/api`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/portfolios/{portfolioId}/stocks` | Add a new stock to a portfolio |
| `GET` | `/portfolios/{portfolioId}/stocks` | Get all stocks in a portfolio |

### Example — Add a stock

**Request**
```http
POST /api/portfolios/1/stocks
Content-Type: application/json
```
```json
{
  "symbol": "TCS",
  "name": "Tata Consultancy Services Ltd",
  "quantity": 5,
  "purchasePrice": 3850.00,
  "purchaseDate": "2024-06-01",
  "investmentType": "STOCK"
}
```

**Investment Types:** `STOCK` | `MUTUAL_FUND` | `ETF` | `CRYPTO`

### Example — Get all stocks

```http
GET /api/portfolios/1/stocks
```

---

## 🌱 Seed Data

On startup, `data.sql` automatically seeds **1 portfolio** with **5 sample investments**:

| # | Symbol | Name | Type |
|---|---|---|---|
| 1 | RELIANCE | Reliance Industries Ltd | STOCK |
| 2 | INFY | Infosys Ltd | STOCK |
| 3 | HDFCBANK | HDFC Bank Ltd | STOCK |
| 4 | NIFTYBEES | Nippon India ETF Nifty BeES | ETF |
| 5 | GOLDBEES | Nippon India ETF Gold BeES | ETF |

---

## 🔗 Dev URLs

| Tool | URL |
|---|---|
| Swagger UI | http://localhost:8080/api/swagger-ui.html |
| OpenAPI Spec | http://localhost:8080/api/v3/api-docs |
| H2 Console | http://localhost:8080/api/h2-console |
| Actuator | http://localhost:8080/api/actuator/health |

> **H2 Console settings:**  
> JDBC URL: `jdbc:h2:mem:investment_tracker` · User: `sa` · Password: *(leave blank)*

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/investmenttracker/
│   │   ├── config/
│   │   │   └── SecurityConfig.java
│   │   ├── controller/
│   │   │   └── InvestmentController.java
│   │   ├── dto/
│   │   │   ├── InvestmentRequest.java
│   │   │   └── InvestmentResponse.java
│   │   ├── entity/
│   │   │   ├── Investment.java
│   │   │   ├── InvestmentType.java      ← Enum: STOCK, MUTUAL_FUND, ETF, CRYPTO
│   │   │   └── Portfolio.java
│   │   ├── repository/
│   │   │   ├── InvestmentRepository.java
│   │   │   └── PortfolioRepository.java
│   │   ├── service/
│   │   │   └── InvestmentService.java
│   │   └── InvestmentTrackerPocApplication.java
│   └── resources/
│       ├── application.yml              ← H2 datasource, JPA, security config
│       ├── application-test.yml         ← Test profile overrides
│       └── data.sql                     ← Seed data (1 portfolio + 5 stocks)
└── test/
    └── java/com/investmenttracker/
        └── InvestmentTrackerPocApplicationTests.java
```

---

## 📝 Notes

- **No Docker needed** — H2 runs entirely in memory.
- **Schema management** — Hibernate `create-drop` auto-creates tables on startup and drops them on shutdown.
- **Security** — Spring Security is included but set to _permit-all_ for POC ease. JWT infrastructure (JJWT) is wired in `pom.xml` and ready to be activated.
- **Swagger** is fully auto-generated — no manual annotations needed beyond `@RestController`.
