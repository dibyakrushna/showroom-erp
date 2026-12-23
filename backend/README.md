# Showroom ERP — Backend

Spring Boot backend infrastructure for **Showroom ERP** (EV Dealership & Showroom Management System).

## Technology Stack

- **Java:** 21
- **Spring Boot:** 3.5.16
- **Build Tool:** Maven
- **Database:** PostgreSQL
- **Migrations:** Flyway (`spring.jpa.hibernate.ddl-auto=validate`)
- **API Docs:** Springdoc OpenAPI 2.10.2 (Swagger UI)
- **Monitoring:** Spring Boot Actuator (`health`, `info`)
- **Testing:** JUnit 5, Mockito, Spring Boot Test, MockMvc, Testcontainers (PostgreSQL)

## Environment Variables

Set these environment variables before running the application (never commit real credentials):

| Variable | Description | Example |
|---|---|---|
| `DB_HOST` | PostgreSQL host | `localhost` |
| `DB_PORT` | PostgreSQL port | `5432` |
| `DB_NAME` | Database name | `showroom_erp` |
| `DB_USERNAME` | Database username | `postgres` |
| `DB_PASSWORD` | Database password | `your_password` |
| `SERVER_PORT` | HTTP port (optional) | `8080` |

## Running Locally

```bash
cd backend
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=showroom_erp
export DB_USERNAME=postgres
export DB_PASSWORD=your_password

mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## Available Endpoints

| Endpoint | Description |
|---|---|
| `GET /actuator/health` | Service health status |
| `GET /actuator/info` | Application metadata |
| `GET /swagger-ui/index.html` | Swagger UI |
| `GET /v3/api-docs` | OpenAPI 3 specification JSON |
| `GET /api/v1/system/ping` | Standardized API response check |
| `POST /api/v1/system/validate` | Jakarta Validation verification endpoint |

## Running Tests

Docker must be running for Testcontainers PostgreSQL integration tests.

```bash
mvn clean verify
```
