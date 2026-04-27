# Project Brief

## System Overview

BA/QA KPI Tracking Tool. Internal web app. Users login with username/password. Admin creates accounts. PMs evaluate BA/QA performance. PD monitors performance. Customizable roles via Master Setup.

## Core Requirements

1. **Login System** - Username/password auth. Admin creates all accounts.
2. **Role-Based Access** - Admin, PD, PM, BA, QA + custom roles via Master Setup.
3. **3-Tier Data Hierarchy** - KRA (theme) → Metric (question) → Evidence (proof)
4. **Dynamic KRAs/Metrics** - Admin configures KRAs, metrics, weights via Master Setup.
5. **Weighted Scoring** - Score × weight = points. Sum = total out of 4.0.
6. **Performance Ratings** - 3.50-4.00: Outstanding, 3.00-3.49: Good, 2.00-2.99: Average, 1.00-1.99: Poor.

## User Roles

| Role | Permissions |
|------|-------------|
| Admin | Master Setup, all access |
| Project Director (PD) | Create projects, view all dashboards |
| Project Manager (PM) | Evaluate team, manage rosters |
| BA | View own scores |
| QA | View own scores |
| Custom | Per admin assignment via Master Setup |

## Master Setup (Admin Only)

- Add/edit/delete custom roles
- Add/edit/delete KRAs
- Add/edit/delete metrics under KRAs
- Set weight per metric (0.01-1.00)
- Set evidence prompt per metric

## Scope

- Login page with username/password
- Admin: Master Setup UI
- PD: Create projects, dashboard
- PM: Add members, submit evaluations
- BA/QA: View own scores
- Spring Boot REST API with JWT auth
- PostgreSQL persistence

## Out of Scope

- SSO/LDAP integration
- Multi-tenant isolation
- Export/print functionality
