# Test Report — React Login Flow (Full-Stack E2E)

**Branch:** `integration-e2e` (backend PR #1 + frontend PR #2 combined)
**Type:** Full-stack UI test with screen recording.
**Result:** All 5 test cases passed. One environment hiccup (backend died mid-run from a prior task's `timeout 600`) was diagnosed and resolved by restarting the backend — not a code bug.

## Environment
- MySQL 8.0 Docker `curdmysql`, db `productdb`, seed user `admin/admin123/ADMIN`.
- Backend Spring Boot on :8080 (`POST /api/auth/login`).
- Frontend Vite dev server on http://localhost:5173.
- Browser: Chrome (maximized).

## Results

### TC1 — Login page renders — PASS
Navigating to http://localhost:5173/ redirects to `/login`. Bootstrap card "Employee Management System", "Sign in to your account", Username + Password inputs, blue Login button.

![Login page](https://app.devin.ai/attachments/5a3e9bff-eee1-45b4-8212-257c4f9f380c/ss_b85ef355.png)

### TC2 — Empty-field validation — PASS
Clicking Login with both fields blank shows the red alert with exact text **"Please enter both username and password."** URL stays `/login`. Verified via `performance.getEntriesByType('resource')` that **no POST to /api/auth/login fired** — client-side validation correctly short-circuits before any network call.

![Empty-field validation](https://app.devin.ai/attachments/ec062ced-9d0f-46a0-915e-aac60e95125b/ss_563e09e1.png)

### TC3 — Invalid login (admin / wrongpassword) — PASS
Red `.alert-danger` with exact text **"Invalid Username or Password"**; URL stays `/login`. Confirmed a real POST to `http://localhost:8080/api/auth/login` fired, so this error is backend-driven (`data.status===false`), distinct from client validation.

![Invalid login error](https://app.devin.ai/attachments/92688ddf-c7eb-4595-b753-d31aea51f0aa/ss_23dd72d7.png)

### TC4 — Valid login (admin / admin123) — PASS
URL becomes `/dashboard`; navbar "Employee Management System" + Logout button; body **"Welcome, admin! You have successfully logged in."**

![Dashboard after valid login](https://app.devin.ai/attachments/f21880da-a865-4f87-aa65-98ab50f27609/ss_4acaa094.png)

### TC5 — Logout — PASS
Clicking Logout returns to `/login` with the empty login form.

![Back to login after logout](https://app.devin.ai/attachments/eaff4463-0e32-4423-82e4-6fec55c4576f/ss_9bd368ef.png)

## Environment note (not a code bug)
On the first valid-login attempt, the app showed **"Unable to reach the server. Please try again."** Investigation: the backend Spring Boot process had gracefully shut down at 18:06:14 because my **earlier task** launched it with `timeout 600` (10-minute cap), which expired mid-session. This is an environment/process-management issue, not a defect in either PR. Notably, this incidentally demonstrated that the **frontend's network-error catch block works correctly** (Login.jsx L29-30). After restarting the backend without a timeout, the valid-login test (TC4) passed.

![Transient network error (backend was down)](https://app.devin.ai/attachments/436d22b7-8b4c-4c0f-9348-eca0029714dd/ss_6773ce69.png)

## Bugs found
None in either PR. Passwords are plaintext by design (per the exercise) — flagged for awareness, not a defect.
