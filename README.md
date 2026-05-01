# ePCR Prototype (React + Spring Boot + MongoDB)

Demo-ready Electronic Patient Care Record system for contracted transport providers.

## Tech Stack
- Frontend: React + Vite
- Backend: Java 17 + Spring Boot 3 + Spring Security + MongoDB
- Database: MongoDB
- Deployment: Docker Compose

## Implemented Features
- Centralized patient care record management with full CRUD
- Support for care levels: Primary, Emergency, Critical
- Dynamic workflow/form templates for incident, safety, clinical services, medications, collision
- Admin-configurable workflow templates (no code changes needed)
- Organization-scoped access for providers
- Role-based access: `ADMIN`, `DOCTOR`, `NURSE`, `MEDICAL_STAFF`, `QUALITY_ASSURANCE`, `SERVICE_PROVIDER`
- QA dashboard for system-level operational and clinical metrics
- JWT authentication and authorization
- Responsive mobile-friendly UI
- Seeded demo data and users

## Folder Structure

```text
.
+-- backend
¦   +-- src/main/java/com/epcr/api
¦   ¦   +-- config
¦   ¦   +-- controller
¦   ¦   +-- dto
¦   ¦   +-- model
¦   ¦   +-- repository
¦   ¦   +-- security
¦   ¦   +-- service
¦   +-- Dockerfile
+-- frontend
¦   +-- src
¦   ¦   +-- components
¦   ¦   +-- pages
¦   ¦   +-- api.js
¦   ¦   +-- App.jsx
¦   ¦   +-- styles.css
¦   +-- Dockerfile
+-- docker-compose.yml
+-- README.md
```

## Quick Start (Docker)
1. `docker compose up --build`
2. Frontend: [http://localhost:5173](http://localhost:5173)
3. Backend: [http://localhost:8080](http://localhost:8080)

## Quick Start (Local Dev)
### Backend
```bash
cd backend
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## Demo Credentials
- Admin: `admin@epcr.com` / `Admin@123`
- Doctor: `doctor@metro.com` / `Doctor@123`
- Nurse: `nurse@metro.com` / `Nurse@123`
- QA: `qa@epcr.com` / `Qa@123456`
- Provider Org: `provider@citycare.com` / `Provider@123`

## API Design Summary
See `docs/API_DESIGN.md`.

## Database Schema
See `docs/DATABASE_SCHEMA.md`.

## Notes
- Seed data auto-initializes on first startup.
- QA endpoint `/api/dashboard/qa` is restricted to Admin and QA roles.
