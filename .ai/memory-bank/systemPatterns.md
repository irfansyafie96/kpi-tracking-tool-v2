# System Patterns

## Architecture

```
[React Frontend] ←→ [Spring Boot REST API + JWT] ←→ [PostgreSQL]
```

## Frontend (React)

- SPA with React 18+
- State managed via React hooks
- JWT stored in localStorage/sessionStorage
- Role-based routing after login
- Component structure:
  - `LoginPage` - Username/password form
  - `AdminLayout` - Master Setup tabs
  - `PDDashboard` - Charts + data table with filters
  - `PMEvaluationForm` - Dynamic metrics grouped by KRA
  - `MemberScoreView` - BA/QA own scores

## Backend (Spring Boot)

- REST API with JWT authentication
- Password hashing with BCrypt
- Role-based endpoint protection
- Calculation engine for weighted scoring
- Key endpoints:
  - `POST /api/auth/login` - Returns JWT
  - `GET/POST /api/roles` - Role CRUD (Admin only)
  - `GET/POST /api/kras` - KRA CRUD (Admin only)
  - `GET/POST /api/metrics` - Metric CRUD (Admin only)
  - `POST /api/users` - Create user (Admin only)
  - `POST /api/projects` - Create project (PD)
  - `GET/POST /api/members` - Add team member
  - `POST /api/evaluations` - Submit evaluation
  - `GET /api/evaluations/dashboard` - Dashboard data
  - `GET /api/evaluations/my-scores` - BA/QA own scores

## Database (PostgreSQL)

### Tables

```sql
users (id, username, password_hash, role_id FK, created_at)
roles (id, role_name, is_custom: boolean, created_at)
kras (id, kra_name, display_order)
metrics (id, kra_id FK, metric_name, weight: decimal, evidence_prompt)
projects (id, project_name, created_at)
project_members (id, project_id FK, user_id FK)
evaluations (id, member_id FK, evaluator_id FK, final_score, performance_rating, evaluation_date)
evaluation_details (id, evaluation_id FK, kra_name, metric_name, score_given 1-4, evidence_remarks)
```

### Relationships

- roles 1→N users
- kras 1→N metrics
- projects 1→N project_members
- project_members 1→N evaluations
- evaluations 1→N evaluation_details

## Key Technical Decisions

1. **JWT auth** - Stateless, stored client-side
2. **BCrypt passwords** - Industry standard hashing
3. **Admin-only Master Setup** - Only admin can modify roles/KRAs/metrics
4. **Server-side score calc** - Prevents tampering
5. **Evidence as text field** - PM pastes links/remarks, no file upload
6. **Dynamic metrics** - KRA/metric structure loaded from DB, not hardcoded

## Component Hierarchy

```
KRA (header, from DB)
  └── Metric (label + weight + inline rubric + score buttons + evidence textarea)
```

## Default Roles

1. Admin - Full access
2. PD - Projects and dashboard
3. PM - Evaluate and manage rosters
4. BA - View own scores
5. QA - View own scores

Admin can create custom roles with specific permissions via Master Setup.
