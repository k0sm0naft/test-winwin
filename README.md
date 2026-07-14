# Test Task — Auth + Data Microservices

Two Spring Boot microservices running via Docker Compose with PostgreSQL.

- **auth-api** (port 8080) — registration, login (JWT), protected `/api/process` endpoint
- **data-api** (port 8081) — `/api/transform` endpoint, accepts only internal requests with shared token

## Run

```bash
docker compose up -d --build
```

## Configuration

All variables are optional with built-in defaults. Override via `.env` file if needed.

| Variable | Default | Description |
|---|---|---|
| `POSTGRES_DB` | `mydatabase` | Database name |
| `POSTGRES_USER` | `myuser` | Database user |
| `POSTGRES_PASSWORD` | `secret` | Database password |
| `POSTGRES_PORT` | `5432` | Port exposed on host |
| `JWT_SECRET` | `mySuperSecret...` | JWT signing key |
| `JWT_EXPIRATION` | `86400000` | Token lifetime (ms) |
| `INTERNAL_TOKEN` | `supersecrettoken` | Shared token for auth-api → data-api |
| `DATA_API_URL` | `http://localhost:8081` | URL for auth-api to reach data-api |

## API

### Register

**Linux / macOS (bash):**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"a@a.com","password":"pass"}'
```

**Windows (PowerShell):**
```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/auth/register `
  -ContentType "application/json" `
  -Body '{"email":"a@a.com","password":"pass"}'
```

### Login

**Linux / macOS (bash):**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"a@a.com","password":"pass"}'
```

**Windows (PowerShell):**
```powershell
$login = Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/auth/login `
  -ContentType "application/json" `
  -Body '{"email":"a@a.com","password":"pass"}'
$login.token
```

### Process

**Linux / macOS (bash):**
```bash
curl -X POST http://localhost:8080/api/process \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{"text":"hello"}'
```

**Windows (PowerShell):**
```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/process `
  -Headers @{ Authorization = "Bearer $token" } `
  -ContentType "application/json" `
  -Body '{"text":"hello"}'
```

## Tech Stack

- Java 21, Spring Boot 4.1.0
- Spring Security + JWT (jjwt 0.12.6)
- Spring Data JPA + PostgreSQL 16
- Flyway for schema migrations
- Docker Compose
