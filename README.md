# SupportDesk

A lightweight help desk ticketing system with two role-based portals: a self-service portal for users and an operator portal for support staff.

> **Status:** MVP in progress. The backend skeleton is up; features are being built milestone by milestone.

---

## Tech Stack

- **Backend:** Java 21, Spring Boot, Spring Data JPA, Flyway, Spring Security (OAuth2/OIDC)
- **Frontend:** Angular, PrimeNG, RxJS *(not started)*
- **Database:** PostgreSQL (Docker)
- **Auth:** Google and Microsoft sign-in, session-based
- **API docs:** SpringDoc OpenAPI + Swagger UI

## Planned Features

- **Users:** sign in, submit tickets, track status, read comments and resolutions
- **Operators:** view all tickets, assign to self, update status, comment, resolve
- **Ticket lifecycle:** `OPEN` → `IN_PROGRESS` → `RESOLVED` → `CLOSED`

## Project Structure

```
supportdesk-root/
├── backend/             # Spring Boot API
├── docker-compose.yml   # Local PostgreSQL
├── .env.example         # Template for local config
└── README.md
```

## Git Commit Conventions

**Per User Story**: `SUP # | Issue Title`

**Unrelated (chores, bugs, hotfix)**: `(chore): fixed this` or `(bug): fixed nav`



## Getting Started

**Prerequisites:** Java 21, Docker Desktop

1. Copy the env template and fill in your values:
   ```powershell
   Copy-Item .env.example .env
   ```
2. Start the database:
   ```powershell
   docker compose up -d
   ```
3. Run the backend:
   ```powershell
   cd backend
   .\mvnw spring-boot:run
   ```

The API runs at `http://localhost:8080`. Swagger UI is at `/swagger-ui.html`.

## Build and Test

```powershell
cd backend
.\mvnw clean verify
```

## Database

PostgreSQL runs in Docker and is exposed on `localhost:5432`. Credentials and the database name come from `.env`.

| Item | Value |
|---|---|
| Host port | `5432` (maps to container `5432`) |
| Volume | `pgdata` (persists across restarts) |

Useful commands:

```powershell
docker compose up -d      # start
docker compose stop       # stop, keep data
docker compose down       # remove container, keep data
docker compose down -v    # remove container AND data
```

If port 5432 is already in use, change the left side of the mapping in `docker-compose.yml` (for example `"5433:5432"`) and update `DB_URL` in `.env` to match.

The database container must be running for the tests to pass.

## Roadmap

1. Project foundation
2. Database and persistence
3. Backend APIs
4. Authentication and authorization
5. Frontend portals
6. Integration and testing
7. Containerization and documentation