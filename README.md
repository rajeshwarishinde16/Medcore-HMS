# Netflix Watch Spaces

A watch party web app. Friends watch the same video in sync, chat, and ask an AI co-pilot about what is on screen.

> **Status:** in development. A box is ticked only when the feature works.

## Features

- [ ] Register and log in (JWT with refresh token)
- [ ] Roles: viewer, host, admin
- [ ] Watch rooms with invite codes
- [ ] Synchronized play, pause and seek
- [ ] Chat, typing indicator, reactions, online list and reconnect
- [ ] Host controls: mute, remove, lock, transfer host
- [ ] AI questions and answers with sources
- [ ] Trivia cards at set times
- [ ] Subtitle swap and group voting
- [ ] Recommendations
- [ ] Dashboard and room statistics
- [ ] Admin timeline upload with validation

## Tech stack

Track: **Full-stack, Java**

| Part | Technology |
| --- | --- |
| Frontend | React (JavaScript), Vite |
| Backend | Java 25, Spring Boot 4.2, Spring WebFlux |
| Real time | WebSockets |
| Database | PostgreSQL, Spring Data JPA, Flyway |
| Security | Spring Security, JWT |
| AI | Gemini API |
| Testing | JUnit, Mockito, Testcontainers |

## Architecture

```
Browser (React)
   |-- REST ------> Spring Boot API ----> PostgreSQL
   |-- WebSocket -> Sync gateway -------> AI engine ----> Gemini API
```

The server holds the playback state of each room. Only the host can change it.

## Project structure

```
.
├── backend/    Spring Boot application
├── frontend/   React application
└── README.md
```

## Setup

### 1. Requirements

JDK 25, Node.js (latest LTS), Docker Desktop, Git, and a Gemini API key.

### 2. Clone the repository

```bash
git clone https://github.com/<your-username>/<your-repo>.git
cd <your-repo>
```

### 3. Set environment variables

| Variable | Example or meaning |
| --- | --- |
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/watchparty` |
| `SPRING_DATASOURCE_USERNAME` | `postgres` |
| `SPRING_DATASOURCE_PASSWORD` | Your database password |
| `DB_PASSWORD` | The same password, used by Docker |
| `JWT_SECRET` | A long random text, at least 32 characters |
| `GEMINI_API_KEY` | Your API key |

On macOS or Linux use `export NAME=value`. On Windows PowerShell use `$env:NAME="value"`.

Never commit passwords or keys.

### 4. Start the database

macOS or Linux:

```bash
docker run --name watchdb -e POSTGRES_PASSWORD="$DB_PASSWORD" -e POSTGRES_DB=watchparty -p 5432:5432 -d postgres
```

Windows PowerShell:

```powershell
docker run --name watchdb -e POSTGRES_PASSWORD="$env:DB_PASSWORD" -e POSTGRES_DB=watchparty -p 5432:5432 -d postgres
```

Next time, run `docker start watchdb`.

### 5. Start the backend

```bash
cd backend
./mvnw spring-boot:run
```

On Windows use `.\mvnw.cmd spring-boot:run`. The API runs at `http://localhost:8080`.

### 6. Start the frontend

Open a second terminal in the project folder.

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

## API (planned)

| Method | Endpoint | Purpose |
| --- | --- | --- |
| POST | `/api/v1/auth/register` | Create an account |
| POST | `/api/v1/auth/login` | Log in |
| POST | `/api/v1/auth/refresh` | Get a new token |
| GET | `/api/v1/titles` | List videos |
| GET | `/api/v1/titles/{id}/timeline?from=&to=` | Timeline entries |
| POST | `/api/v1/admin/titles/{id}/timeline` | Upload a timeline (admin) |
| POST | `/api/v1/watch-spaces` | Create a room |
| POST | `/api/v1/watch-spaces/join` | Join a room |
| POST | `/api/v1/watch-spaces/{id}/ai/ask` | Ask the AI |
| GET | `/api/v1/recommendations` | Recommended videos |
| GET | `/api/v1/dashboard` | User history |
| GET | `/api/v1/watch-spaces/{id}/analytics` | Room statistics |

## WebSocket events (planned)

Message format: `{ event, watchSpaceId, payload, ts }`

- `room.playback.update`
- `room.presence.update`
- `room.chat.message`
- `room.ai.trivia`, `room.ai.answer`
- `room.variation.voteOpen`, `room.variation.applied`
- `room.sync.ping`, `room.sync.pong`

## Tests

```bash
cd backend
./mvnw test
```

## Performance

| Measure | Target | Measured |
| --- | --- | --- |
| Sync difference between users | under 100 ms (limit 250 ms) | Not measured yet |
| API response (P95) | under 200 ms | Not measured yet |
| AI answer (P95) | under 3 s | Not measured yet |

## Known limitations

- Runs locally; not deployed for public use.
- Uses sample videos and generated test data.

## Author

Rajeshwari