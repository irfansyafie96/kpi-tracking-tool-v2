# Active Context

## Current Work Focus

Memory bank update. New requirements: login system, custom roles via Master Setup.

## Recent Changes

- 2026-04-25: Memory bank created with original requirements (no-login, 2 roles)
- 2026-04-25: Updated to login system with 5 default roles + custom roles

## Next Steps

1. Set up Spring Boot backend with JWT auth
2. Set up React frontend with login page
3. Create PostgreSQL schema (users, roles, kras, metrics tables)
4. Implement Master Setup APIs (Admin)
5. Implement frontend Master Setup UI
6. Implement remaining role-based UIs

## Active Decisions

| Decision | Rationale |
|----------|-----------|
| JWT auth | Stateless, scales well, no server-side session |
| BCrypt hashing | Industry standard, secure |
| Dynamic KRA/metric from DB | Admin can customize via Master Setup |
| Server-side score calc | Prevents client manipulation |
| Admin-only Master Setup | Only admin can modify framework |

## Patterns & Preferences

- RESTful API design
- Role-based route protection in React
- JWT token attached to all API requests
- KRA grouping in UI loaded dynamically from DB
- Inline rubric in form = better UX
- Dashboard filters: project dropdown + employee dropdown

## Learnings & Insights

- Default roles: Admin, PD, PM, BA, QA
- Custom roles created via Master Setup
- Admin creates all user accounts
- BA/QA can view own scores only
- KRAs and metrics are dynamic (stored in DB), not hardcoded
