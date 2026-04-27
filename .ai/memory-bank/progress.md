# Progress

## Build Status

**Phase: Planning/Setup**

Memory bank updated with new requirements. Nothing built yet.

## What Works

- Memory bank documentation complete with new requirements

## What's Left to Build

### Backend
- [ ] Spring Boot project scaffold
- [ ] PostgreSQL schema (users, roles, kras, metrics + existing tables)
- [ ] JWT authentication filter
- [ ] BCrypt password encoding
- [ ] Auth controller (login endpoint)
- [ ] Role controller (CRUD, Admin only)
- [ ] KRA controller (CRUD, Admin only)
- [ ] Metric controller (CRUD, Admin only)
- [ ] User controller (create user, Admin only)
- [ ] Project/Member/Evaluation controllers
- [ ] Scoring calculation service
- [ ] Input validation

### Frontend
- [ ] React + Vite project scaffold
- [ ] Login page with form
- [ ] JWT storage and interceptors
- [ ] Role-based route protection
- [ ] Admin Master Setup UI (tabs: Roles, KRAs, Metrics)
- [ ] PD dashboard (filters, charts, data table)
- [ ] PM evaluation form (dynamic metrics from API)
- [ ] BA/QA own scores view
- [ ] API integration layer

### Database
- [ ] Schema creation script (all 7 tables)
- [ ] Seed data for default roles
- [ ] Seed data for default KRAs/metrics

## Known Issues

None yet.

## Evolution Log

| Date | Change |
|------|--------|
| 2026-04-25 | Memory bank created, project scope defined |
| 2026-04-25 | Added login system, custom roles, Master Setup |
