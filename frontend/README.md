# EMS Frontend

React (Vite) + Bootstrap login page for the Employee Management System. Calls the Spring Boot backend at `POST /api/auth/login`.

## Run

```bash
npm install
npm run dev
```

App runs on http://localhost:5173 (the origin allowed by the backend's CORS config).

The backend base URL defaults to `http://localhost:8080` and can be overridden with `VITE_API_BASE_URL`.

## Routes
- `/login` — username/password form, validates empty fields, calls the login API.
- `/dashboard` — shown after a successful login.
