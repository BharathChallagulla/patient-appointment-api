# Patient Appointment API

A RESTful API for scheduling appointments between patients and doctors, built with Spring Boot.

## Tech Stack

- **Java 21** + **Spring Boot 3.5**
- **PostgreSQL** — primary database
- **Flyway** — database migrations
- **Spring Security** + **JWT** — authentication & authorization
- **Springdoc OpenAPI** — Swagger UI docs
- **Docker** + **Docker Compose** — containerized local development
- **Lombok** — boilerplate reduction

## Features

- JWT-based authentication (register, login)
- Role-based access control — `ADMIN`, `DOCTOR`, `PATIENT`
- Patient, Doctor, Slot, and Appointment management
- Slot conflict detection — prevents double booking
- Global exception handling with clean JSON error responses
- Swagger UI for interactive API exploration

## Getting Started

### Prerequisites

- Java 21
- Docker Desktop
- Maven 3.9+

### Setup

**1. Clone the repo**
```bash
git clone https://github.com/BharathChallagulla/patient-appointment-api.git
cd patient-appointment-api
```

**2. Set environment variables**

Copy `.env.example` and fill in your values:
```bash
cp .env.example .env
```

Or set them directly in your IDE run configuration:
```
DB_USERNAME=appointment_user
DB_PASSWORD=appointment_pass
DB_NAME=appointment_db
JWT_SECRET=your_jwt_secret
```

**3. Start the database**
```bash
docker compose up -d
```

**4. Run the application**
```bash
mvn spring-boot:run
```

App starts on `http://localhost:8080`

## API Documentation

Swagger UI is available at:
```
http://localhost:8080/swagger-ui.html
```

### Authentication

1. Register a user — `POST /api/auth/register`
2. Login — `POST /api/auth/login` — returns a JWT token
3. Click **Authorize** in Swagger UI and paste the token
4. All protected endpoints will include the token automatically

## Endpoints

### Auth — public
| Method | Route | Description |
|--------|-------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and get JWT token |

### Patients — `ADMIN`, `DOCTOR`
| Method | Route | Description |
|--------|-------|-------------|
| POST | `/api/patients/` | Create a patient |
| GET | `/api/patients/` | Get all patients |
| GET | `/api/patients/{id}` | Get patient by ID |
| PUT | `/api/patients/{id}` | Update patient |
| DELETE | `/api/patients/{id}` | Delete patient |

### Doctors — `ADMIN`
| Method | Route | Description |
|--------|-------|-------------|
| POST | `/api/doctors/` | Create a doctor |
| GET | `/api/doctors/` | Get all active doctors |
| GET | `/api/doctors/{id}` | Get doctor by ID |
| PUT | `/api/doctors/{id}` | Update doctor |
| PATCH | `/api/doctors/{id}/deactivate` | Deactivate doctor |

### Slots — `ADMIN`, `DOCTOR`
| Method | Route | Description |
|--------|-------|-------------|
| POST | `/api/slots/` | Create a slot |
| GET | `/api/slots/available/{doctorId}` | Get available slots for a doctor |

### Appointments — `PATIENT`, `ADMIN`
| Method | Route | Description |
|--------|-------|-------------|
| POST | `/api/appointments/` | Book an appointment |
| PATCH | `/api/appointments/{id}/cancel` | Cancel an appointment |
| PATCH | `/api/appointments/{id}/complete` | Complete an appointment |
| GET | `/api/appointments/patient/{patientId}` | Get appointments by patient |

## Project Structure

```
src/main/java/com/appointments/
├── controller/       REST controllers
├── service/          Business logic
├── repository/       Spring Data JPA repositories
├── model/            JPA entities
├── dto/
│   ├── request/      Incoming request records
│   └── response/     Outgoing response records
├── security/         JWT filter, service, config
├── exception/        Global exception handler
└── config/           Swagger config

src/main/resources/
├── application.yml
└── db/migration/     Flyway SQL migrations
```

## Environment Variables

| Variable | Description |
|----------|-------------|
| `DB_USERNAME` | PostgreSQL username |
| `DB_PASSWORD` | PostgreSQL password |
| `DB_NAME` | PostgreSQL database name |
| `JWT_SECRET` | Base64 encoded JWT signing secret |

## Database Migrations

Flyway runs automatically on startup. Migrations are in `src/main/resources/db/migration/`:

| Version | Description |
|---------|-------------|
| V1 | Create user_accounts table |
| V2 | Create patients and doctors tables |
| V3 | Create slots and appointments tables |