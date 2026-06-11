# SalesMinerals API

REST API for managing mineral stockpile sales for **Sominkor**. Built with Spring Boot 3.5 and Java 21.

## Requirements

- Java 21+
- Maven 3.8+ (or use the included `./mvnw` wrapper)
- PostgreSQL 14+

## Database Setup

Create the database and user in PostgreSQL:

```sql
CREATE USER sominkor WITH PASSWORD 'password';
CREATE DATABASE sominkordb OWNER sominkor;
GRANT ALL PRIVILEGES ON DATABASE sominkordb TO sominkor;
```

DDL auto-update is **disabled** — apply your schema migrations manually before starting the application.

## Configuration

All configuration is in `src/main/resources/application.properties`.

| Property | Default | Description |
|---|---|---|
| `server.port` | `8070` | HTTP port |
| `spring.datasource.url` | `jdbc:postgresql://localhost:5432/sominkordb` | Database URL |
| `spring.datasource.username` | `sominkor` | DB username |
| `spring.datasource.password` | `password` | DB password |
| `security.jwt.secret-key` | (hex string) | JWT signing key — override via `JWT_SECRET_KEY` env var |
| `security.jwt.expiration-time` | `3600000` | Access token TTL in ms (1 hour) |
| `security.jwt.refresh-expiration-time` | `604800000` | Refresh token TTL in ms (7 days) |

For production, always set the JWT secret via the environment variable:

```bash
export JWT_SECRET_KEY=<your-64-char-hex-secret>
```

## Running the Application

```bash
# Build
./mvnw clean package -DskipTests

# Run
./mvnw spring-boot:run

# Or run the jar directly
java -jar target/salesminerals-0.0.1-SNAPSHOT.jar
```

The API will be available at `http://localhost:8070`.

## Authentication

All endpoints require a JWT Bearer token except `POST /api/auth/login`.

### Login

```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "your_username",
  "password": "your_password"
}
```

Response:

```json
{
  "accessToken": "<jwt>",
  "refreshToken": "<jwt>"
}
```

Use the `accessToken` in subsequent requests:

```
Authorization: Bearer <accessToken>
```

### Logout

```http
POST /api/auth/logout
Authorization: Bearer <token>
```

Invalidated tokens are held in memory and will be valid again if the server restarts.

## API Endpoints

All list endpoints support Spring Data pagination query params: `?page=0&size=20`.

| Resource | Base path |
|---|---|
| Auth | `/api/auth` |
| Users | `/api/users` |
| Minerals | `/api/minerals` |
| Sections | `/api/sections` |
| Batches | `/api/batches` |
| Mineral Loads | `/api/loads` |
| Providers | `/api/providers` |
| Drivers | `/api/drivers` |
| Dump Trucks | `/api/dump-trucks` |
| Cooperatives | `/api/cooperatives` |
| Discounts | `/api/discounts` |
| Stock | `/api/stock` |
| Excel Reports | `/api/excel` |

Standard CRUD pattern per resource: `GET /`, `GET /{id}`, `POST /`, `PUT /{id}`, `DELETE /{id}`.

Mineral Loads also expose a search endpoint:

```
GET /api/loads/search?internalBatchId=<value>
```

### Excel Export

```http
GET /api/excel/loads
Authorization: Bearer <token>
```

Returns an `.xlsx` file with all mineral load records.

## User Roles

Users are assigned one or more roles from:

| Role | Description |
|---|---|
| `USER` | Default role for all new users |
| `ADMIN` | Administrator |
| `MODERATOR` | Content moderator |

## Running Tests

```bash
./mvnw test

# Single test class
./mvnw test -Dtest=SalesmineralsApplicationTests
```
