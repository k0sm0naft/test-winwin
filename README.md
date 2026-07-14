# Test Task — Auth + Data Microservices

Two Spring Boot microservices running via Docker Compose with PostgreSQL.

- **auth-api** (port 8080) — registration, login (JWT), protected `/api/process` endpoint
- **data-api** (port 8081) — `/api/transform` endpoint, accepts only internal requests with shared token

## Repo Structure

```
/auth-api/src/main/resources/db/migration/  — Reference SQL init script
/data-api/
docker-compose.yml
README.md
```

## Quick Start

```bash
docker compose up -d --build
```

All environment variables have built-in defaults in `application.yaml`, so the project works out of the box without `.env`.

## Configuration

All variables are optional. Defaults live in `application.yaml`. You can override any of them via `.env` file.

### Full list of variables

| Variable | Default | Description |
|---|---|---|
| `POSTGRES_DB` | `mydatabase` | Database name |
| `POSTGRES_USER` | `myuser` | Database user |
| `POSTGRES_PASSWORD` | `secret` | Database password |
| `POSTGRES_PORT` | `5432` | Port exposed on host |
| `JWT_SECRET` | `mySuperSecret...` | JWT signing key (change in production!) |
| `JWT_EXPIRATION` | `86400000` | Token lifetime in milliseconds |
| `INTERNAL_TOKEN` | `supersecrettoken` | Shared token for auth-api → data-api calls |
| `DATA_API_URL` | `http://data-api:8081` | Internal URL for auth-api to reach data-api |

### Example `.env`

```
POSTGRES_DB=auth_prod
POSTGRES_USER=auth_user
POSTGRES_PASSWORD=strong_password_here
POSTGRES_PORT=5432
JWT_SECRET=replace_with_random_64_char_string
JWT_EXPIRATION=3600000
INTERNAL_TOKEN=replace_with_random_token
DATA_API_URL=http://data-api:8081
```

## Database Schema

Schema is auto-created by Hibernate (`ddl-auto: update`). Tables:
- `users` — id (UUID), email (unique), password_hash
- `processing_log` — id (UUID), user_id (FK), input_text, output_text, created_at

Init SQL script available at `auth-api/src/main/resources/db/migration/V1__init.sql` for reference.

## Test

### 1. Register

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"a@a.com","password":"pass"}'
```

Expected: `201 Created`

### 2. Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"a@a.com","password":"pass"}'
```

Expected: `200 OK` with `{ "token": "<jwt>" }`

### 3. Process

```bash
curl -X POST http://localhost:8080/api/process \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{"text":"hello"}'
```

Expected: `{ "result": "OLLEH" }` and a row in `processing_log`

## Tech Stack

- Java 21, Spring Boot 4.1.0
- Spring Security + JWT (jjwt 0.12.6)
- Spring Data JPA + PostgreSQL 16
- Hibernate auto-DDL for schema management
- Docker Compose
