# Restaurant Table Booking

A multi-restaurant table booking platform. Customers choose a table on a restaurant's floor plan, verify their email and manage their booking from the links they receive by email. Restaurant staff manage tables, opening hours and bookings from an admin panel.

The documentation describes the full target design. Each item has a status: **Implemented**, **In progress** (partially implemented) or **Planned** (designed, not implemented).

## Features

All features below are **Planned**.

### For customers
- Browse a restaurant's floor plan and pick the table (or table combination) they want.
- Book for a date, time and party size within the restaurant's opening hours.
- Verify their email with a one-time code to secure the booking.
- Confirm attendance, cancel or reschedule from the link in their emails.
- See their past and upcoming bookings across all restaurants, by verifying their email.

### For restaurants
- Configure opening hours, closures, booking duration and other booking rules.
- Draw the floor plan: dining areas, tables, seats and combinable tables.
- View, create (phone and walk-in), cancel and reschedule bookings.
- Check guests in and mark no-shows.
- Manage staff accounts with the **Owner** and **Host** roles.
- Audit log of every change made by staff.

### Platform
- Email confirmation, reminder and cancellation messages.
- Automatic cancellation when a booking is not confirmed in time.
- Rate limiting on public endpoints and JWT authentication for staff.

## Tech stack

| Layer | Technology | Status |
|---|---|---|
| Backend | Java 21, Spring Boot 4 (Web MVC, Data JPA, Validation, Security) | In progress |
| Database | PostgreSQL, migrations with Flyway | In progress |
| Messaging | Apache Kafka (domain events and email notifications) | Planned |
| Authentication | Spring Security with JWT | Planned |
| API docs | OpenAPI via springdoc (`/swagger-ui.html`) | Planned |
| Frontend | React + TypeScript (customer site and admin panel) | Planned |
| Email | SMTP provider; Mailpit for local development | Planned |

The reasons behind the main choices are recorded in [Architecture Decision Records](docs/adr/).

## Repository layout

```
.
├── README.md                 
├── docs/
│   ├── business-rules.md     <- requirements, booking rules and lifecycle
│   ├── architecture.md       <- components, flows, security, configuration
│   ├── api.md                <- REST API design
│   ├── database.md           <- target PostgreSQL schema
│   ├── glossary.md           <- domain terms (EN ↔ PT)
│   └── adr/                  <- architecture decision records
├── api/                      <- Spring Boot application
│   ├── build.gradle
│   ├── compose.yaml
│   ├── .env.example          <- template for the local .env file
│   └── src/
└── database/                 <- database schemas, track record of SQL scripts
```

## Getting started (backend)

### Requirements
- JDK 21, with `JAVA_HOME` pointing to it (Gradle itself does not run on Java 16 or older)
- Docker, running (for PostgreSQL and the tests; Kafka and Mailpit once they are added to `compose.yaml`)

### Configuration
The application reads its database connection from environment variables or from an `api/.env` file (ignored by Git). Create the file from the template:

```bash
cd api
cp .env.example .env
```

Then fill in the values. `compose.yaml` creates the local database with the same user and password:

```properties
DB_URL=jdbc:postgresql://localhost:5432/restaurant_booking
DB_USER=restaurant_booking
DB_PASSWORD=change-me
```

The full list of planned variables is in [architecture.md → Configuration](docs/architecture.md#configuration).

### Run

Run these commands from `api/`.

Start the application. Spring Boot starts the PostgreSQL container from `compose.yaml` automatically:

```bash
./gradlew bootRun
```

Run the tests. They start their own PostgreSQL and Kafka containers with Testcontainers:

```bash
./gradlew test
```

> **Note:** the application is only a skeleton so far: it has no endpoints, entities or Flyway migrations, so the database starts empty. See [database.md → Current state vs. target](docs/database.md#current-state-vs-target).

## Documentation

| Document | Content |
|---|---|
| [Business rules](docs/business-rules.md) | Actors, functional requirements (FR), business rules (BR), booking lifecycle, non-functional requirements (NFR) |
| [Architecture](docs/architecture.md) | System context, backend modules, main flows, events, security, configuration |
| [API](docs/api.md) | Endpoints, authentication, request/response formats, errors |
| [Database](docs/database.md) | Target schema, constraints, indexes and migration notes |
| [Glossary](docs/glossary.md) | Domain vocabulary and naming conventions |
| [ADRs](docs/adr/) | Architecture decisions and their trade-offs |

Requirement and rule IDs (`FR-xx`, `BR-xx`, `NFR-xx`) are stable: reference them in commits, issues and pull requests.
