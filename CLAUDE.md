# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**salesminerals** is a Spring Boot 3.5 REST API (Java 21) for managing mineral stockpile sales for "sominkor". It handles mineral loads, batches, cooperatives, providers, drivers, dump trucks, discounts, and stock — with JWT authentication and Excel report export.

## Commands

```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run

# Run tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=SalesmineralsApplicationTests

# Skip tests during build
./mvnw clean package -DskipTests
```

The server starts on port **8070**. The database is PostgreSQL at `localhost:5432/sominkordb` (user: `sominkor`, password: `password`). DDL auto-update is disabled — schema changes must be applied manually.

## Architecture

The codebase follows a layered architecture under `com.sominkor.salesminerals`:

- **`api/controller/`** — REST controllers. Each resource has its own controller (e.g. `MineralLoadController`, `BatchController`). Auth endpoints live under `/api/auth/**` (public); all others require JWT.
- **`application/service/`** — Business logic services. Services resolve related entities by ID from their respective repositories before saving, and throw `ResourceNotFoundException` for missing references.
- **`domain/model/`** — JPA entities with `@PrePersist`/`@PreUpdate` hooks that set `createdAt`/`updatedAt` automatically.
- **`domain/repository/`** — Spring Data JPA repositories (one per entity).
- **`domain/mapper/`** — Manual mappers extending `GenericMapper<E, D>` that convert between entities and DTOs. Each mapper implements `toDto`, `toEntity`, and optionally `updateEntity` (for partial updates).
- **`dto/`** — Data transfer objects used in API request/response. Report-specific DTOs are in `dto/report/` using the `ReportValue` sealed hierarchy (`StrVal`, `NumVal`).
- **`jwt/`** — `JwtService` (token generation/validation via JJWT 0.12.3), `LogoutService` (logout handler), `TokenBlacklistService` (in-memory blacklist for invalidated tokens).
- **`security/`** — `JwtAuthenticationFilter` (per-request token validation) and `JwtAuthenticationEntryPoint` (401 response for unauthenticated access).
- **`config/`** — `SecurityConfig` (stateless JWT filter chain, BCrypt, logout wiring) and `CorsConfig`.
- **`exception/`** — `GlobalExceptionHandler` (`@RestControllerAdvice`) handles `ResourceNotFoundException`, `DuplicateResourceException`, `BadCredentialsException`, and validation errors.
- **`report/excel/`** — `ExcelService` queries data and builds rows as `List<ReportValue>`; `ExcelBuilder` renders them to `.xlsx` via Apache POI. `ExcelController` streams the result as a download.
- **`util/CodeUtil`** — Generates sequential internal batch codes in the format `<prefix>-<sequence>` or `<prefix>-<group>-<sequence>`. `Batch.codeCounter` tracks the last issued code; `MineralLoadService` calls `isGeneratedCode`/`generateCode` to auto-increment on create.

## Key Domain Relationships

- A **Batch** belongs to a **Section** and a **Mineral**, and tracks processing/drying dates and a `codeCounter` for auto-generating `internalBatchId` values.
- A **MineralLoad** (the central transaction entity) links a Batch, DumpTruck, Driver, Provider, and Cooperative, and holds gross/net/truck weights plus an auto-generated `internalBatchId`.
- A **MineralLoad** has a one-to-many to **AgreedMineralLaw** (cascade all, orphan removal).
- **CooperativeDiscount** links a Cooperative to a Discount.

## Security

- JWT secret is read from `${JWT_SECRET_KEY}` env var (with a default in `application.properties` — override in production).
- Token expiry: 1 hour (access), 7 days (refresh).
- Tokens invalidated at logout are held in `TokenBlacklistService`'s in-memory set — this does not survive restarts.
