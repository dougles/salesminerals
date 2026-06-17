# SalesMinerals API

REST API for managing mineral stockpile sales for **Sominkor**. Built with Spring Boot 3.5 and Java 21.

## Requirements

- Java 21+
- Maven 3.8+
- PostgreSQL 14+ (only for local development — tests use H2 in-memory)

## Database Setup

Create the database and user in PostgreSQL:

```sql
CREATE USER sominkor WITH PASSWORD 'password';
CREATE DATABASE sominkordb OWNER sominkor;
GRANT ALL PRIVILEGES ON DATABASE sominkordb TO sominkor;
```

Or use Docker Compose:

```bash
docker-compose up -d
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
mvn clean package -DskipTests

# Run
mvn spring-boot:run

# Or run the jar directly
java -jar target/salesminerals-0.0.1-SNAPSHOT.jar
```

The API will be available at `http://localhost:8070`.

## Running Tests

Tests use **H2 in-memory database** — no PostgreSQL required.

```bash
mvn test

# Single test class
mvn test -Dtest=SalesmineralsApplicationTests
```

## Docker

Build and run the application with Docker:

```bash
docker build -t salesminerals:1.0 .
docker run -p 8070:8070 -e JWT_SECRET_KEY=<your-secret> salesminerals:1.0
```

## Kubernetes

Manifests are located in `kubernetes/`. Apply them in order:

```bash
kubectl apply -f kubernetes/00-namespace.yaml
kubectl apply -f kubernetes/01-config.yaml
kubectl apply -f kubernetes/02-postgres.yaml
kubectl apply -f kubernetes/03-app.yaml
```

> Before applying, replace the secret values in `01-config.yaml` or create the secret manually:
> ```bash
> kubectl create secret generic db-secret \
>   --namespace=miapp \
>   --from-literal=POSTGRES_USER=appuser \
>   --from-literal=POSTGRES_PASSWORD=supersecret \
>   --from-literal=JWT_SECRET_KEY=<your-secret>
> ```

The app runs with **2 replicas** behind a ClusterIP Service. Add a LoadBalancer or Ingress to expose it externally.

## Health & Monitoring

Spring Boot Actuator endpoints (no authentication required):

| Endpoint | Description |
|---|---|
| `GET /actuator/health` | Overall application health |
| `GET /actuator/health/liveness` | Kubernetes liveness probe |
| `GET /actuator/health/readiness` | Kubernetes readiness probe |
| `GET /actuator/info` | Application name and version |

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

| Role | Description |
|---|---|
| `USER` | Default role for all new users |
| `ADMIN` | Administrator |
| `MODERATOR` | Content moderator |
