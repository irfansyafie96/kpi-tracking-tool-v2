# Progress

## Build Status

**Phase: Backend Core Ready**

Spring Boot project scaffolded. Entities and migrations created. PostgreSQL tables verified via DBeaver. Build compiles successfully.

## What Works

- Memory bank documentation complete
- Spring Boot 4.0.6 project scaffolded
- Docker PostgreSQL running on port 5434
- 8 JPA entity classes created
- JpaConfig with @EnableJpaAuditing
- 9 Flyway migration files (V1-V9)
- application.properties configured
- Build compiles successfully
- Flyway migrations run on startup - tables created
- PostgreSQL tables verified via DBeaver

## What's Left to Build

### Backend
- [x] Spring Boot project scaffold
- [x] JPA entity classes (8 entities)
- [x] JpaConfig for auditing
- [x] Flyway migration files (V1-V9)
- [x] application.properties configuration
- [x] Test build compiles successfully
- [x] Verify Flyway migrations run
- [ ] Repository interfaces (Spring Data JPA)
- [ ] JWT authentication (Spring Security + BCrypt)
- [ ] Auth controller (login endpoint)
- [ ] Role/KRA/Metric/User controllers (Admin CRUD)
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

## Known Issues

- Migration files were initially in wrong location (backend/db/migration/) - moved to correct location (backend/src/main/resources/db/migration/)
- BIGINT vs INTEGER mismatch - resolved by changing SERIAL to BIGSERIAL for PKs and INTEGER to BIGINT for FKs
- flyway:clean disabled by default - resolved by using flyway:clean Maven goal with config

## Fixes Applied

- 2026-04-28: Fixed Flyway migration files location from backend/db/migration/ to backend/src/main/resources/db/migration/
- 2026-04-28: Changed SERIAL to BIGSERIAL for all primary key columns
- 2026-04-28: Changed INTEGER to BIGINT for all foreign key columns
- 2026-04-28: Enabled Lombok annotation processing in IntelliJ
- 2026-04-28: Removed runtime scope from PostgreSQL driver dependency

## Evolution Log

| Date | Change |
|------|--------|
| 2026-04-27 | Memory bank created, project scope defined |
| 2026-04-27 | Added login system, custom roles, Master Setup |
| 2026-04-27 | Docker PostgreSQL setup, initial commit |
| 2026-04-28 | Spring Boot scaffold, entities, Flyway migrations |
| 2026-04-28 | Build successful, PostgreSQL tables verified |
