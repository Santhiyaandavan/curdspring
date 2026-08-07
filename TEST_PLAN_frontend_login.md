# Test Plan — React Login Flow (Full-Stack E2E, PR #2 frontend + PR #1 backend)

## Environment (setup done)
- MySQL 8.0 Docker `curdmysql`, `productdb`, seed user admin/admin123/ADMIN (confirmed).
- Backend Spring Boot on :8080 (POST /api/auth/login returns 200).
- Frontend Vite dev server on http://localhost:5173.
- Browser: Chrome, maximized. Record the whole flow.

## Code references
- Login.jsx: empty-field validation L16-19 ("Please enter both username and password."); axios POST L23; navigate on data.status L24-25; error alert L26-27; network error L29-30. Error rendered in `.alert-danger` L43-47.
- Dashboard.jsx: navbar + Logout button L17-19; "Welcome, {username}!" L28; logout → /login L8-10.
- main.jsx routes: /login, /dashboard.

## Test Cases (recorded, annotated)

### TC1 — Login page renders
- Navigate to http://localhost:5173/ → redirects to /login.
- Pass: Card titled "Employee Management System", "Sign in to your account", Username + Password inputs, blue "Login" button, Bootstrap card styling visible in screenshot.

### TC2 — Empty-field validation
- With both fields blank, click Login.
- Pass: red alert with EXACT text "Please enter both username and password." appears; URL stays /login; NO network POST fires (verify via console/network — a broken validation would POST). Screenshot the alert.

### TC3 — Invalid login (admin / wrongpassword)
- Type admin / wrongpassword, click Login.
- Pass: red `.alert-danger` with EXACT text "Invalid Username or Password"; URL stays /login. This came from backend data.status===false (distinguishes from client validation). Screenshot.

### TC4 — Valid login (admin / admin123)
- Type admin / admin123, click Login.
- Pass: URL becomes /dashboard; navbar "Employee Management System" + Logout button; body "Welcome, admin! You have successfully logged in." Screenshot.

### TC5 — Logout
- Click Logout on dashboard.
- Pass: URL returns to /login; login card shown again.

## Evidence
Screenshots: login page (TC1), invalid error (TC3), dashboard (TC4). Recording covers TC1→TC5 continuously with annotations.
