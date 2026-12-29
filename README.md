# MedCore HMS

A hospital management platform that brings appointments, medical records, prescriptions, lab, pharmacy and billing into one role-based web application. Several hospitals can use one deployment, and each sees only its own data.

## Features

- **Secure sign-in:** email OTP verification, JWT access tokens and rotating refresh tokens
- **Role-based access:** Super Admin, Hospital Admin, Doctor, Nurse, Receptionist, Lab Technician, Pharmacist, Accountant and Patient
- **Hospital setup:** hospital onboarding, departments and doctor profiles
- **Appointments:** weekly doctor schedules, slot booking and double-booking prevention
- **Medical records:** vitals, diagnosis, treatment plan and allergies
- **Prescriptions:** medicine search, dosage details and PDF download
- **Laboratory:** test orders, result upload and report approval
- **Pharmacy:** batch inventory, FIFO dispensing, expiry and low-stock alerts
- **Billing:** itemised invoices, cash and Razorpay payments
- **Notifications:** email and real-time in-app alerts
- **Dashboards and patient portal:** role-specific views, records, reports and invoices

## Tech Stack

| Layer | Technologies |
| --- | --- |
| Backend | Java 21, Spring Boot, Spring Security, Spring Data JPA, Flyway |
| Frontend | React, Vite, React Router, Tailwind CSS, TanStack Query, Zustand |
| Database | PostgreSQL 16 |
| Real time | Spring WebSocket (STOMP) |
| API documentation | springdoc-openapi (Swagger UI) |
| Testing | JUnit 5, Mockito, Testcontainers, Vitest, Playwright |
| DevOps | Docker Compose, GitHub Actions, Nginx |

## Project Structure

```text
medcore/
├── backend/          Spring Boot REST API
├── frontend/         React application
├── docker-compose.yml
├── nginx.conf
└── .env.example
```

## Getting Started

### Prerequisites

- Java 21
- Node.js 22.12 or newer
- Docker Desktop
- Git

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/medcore-hms.git
cd medcore-hms
```

### 2. Configure environment variables

```bash
cp .env.example .env
```

| Variable | Purpose |
| --- | --- |
| `DB_URL` | JDBC URL, for example `jdbc:postgresql://localhost:5432/medcore` |
| `DB_USERNAME`, `DB_PASSWORD` | Database credentials |
| `JWT_SECRET` | Random secret of at least 256 bits |
| `FIELD_ENCRYPTION_KEY` | Key for encrypting diagnosis and notes |
| `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD` | Email delivery |
| `RAZORPAY_KEY_ID`, `RAZORPAY_KEY_SECRET`, `RAZORPAY_WEBHOOK_SECRET` | Razorpay test mode |

### 3. Start the database

```bash
docker compose up -d postgres
```

### 4. Run the backend

On macOS, Linux or Git Bash:

```bash
set -a; source .env; set +a
cd backend
./mvnw spring-boot:run
```

- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

### 5. Run the frontend

In a second terminal, from the project root:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

## Running Tests

From the project root:

```bash
(cd backend && ./mvnw verify)
(cd frontend && npm test)
```

Docker must be running for the backend integration tests.

## Security

- Passwords hashed with BCrypt (strength 12)
- Hospital data isolation enforced on the server
- Sensitive medical fields encrypted at rest
- Audit log for create, update and delete actions
- Secrets kept in environment variables, never in Git

