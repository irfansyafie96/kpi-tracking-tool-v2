# Active Context

## Current Work Focus

Backend core ready. Build successful, tables created. Next: JWT authentication and repository interfaces.

## Recent Changes

- 2026-04-28: Build compiles successfully
- 2026-04-28: Flyway migrations run - all 9 tables created
- 2026-04-28: PostgreSQL tables verified in DBeaver
- 2026-04-28: BIGINT/INTEGER type mismatch fixed in migrations
- 2026-04-28: Created 8 JPA entity classes (Role, Users, MetricKRA, Metrics, Projects, ProjectMembers, Evaluation, EvaluationDetails)
- 2026-04-28: Created JpaConfig with @EnableJpaAuditing
- 2026-04-28: Spring Boot 4.0.6 project scaffolded
- 2026-04-28: PostgreSQL container running on port 5434

## Next Steps

1. Create Repository interfaces (Spring Data JPA)
2. Implement Spring Security + JWT authentication
3. Create Auth controller (login endpoint)
4. Create User controller (Admin CRUD)
5. Test login flow
6. Implement remaining controllers

## Active Decisions

| Decision | Rationale |
|----------|-----------|
| Spring Boot 4.0.6 | User preference |
| JPA Auditing (@CreatedDate) | Centralized timestamp handling |
| Flyway for migrations | Version-controlled schema |
| @ManyToOne for FK relationships | Proper JPA relationship mapping |
| Denormalized evaluation_details | Historical snapshot of KRA/metric names |
| BigDecimal for weight/score | Precision for decimal calculations |
| BIGSERIAL for PKs | Matches Long type in JPA |
| BIGINT for FKs | Matches referenced PK type |
| DBeaver for DB GUI | User chose to try DBeaver |

## Patterns & Preferences

- RESTful API design
- Role-based route protection in React
- JWT token attached to all API requests
- KRA grouping in UI loaded dynamically from DB
- Entity naming: plural class names (Users, Projects, Metrics)
- Java camelCase for fields, @Column maps to snake_case in DB

## Technical Learnings

- @OneToMany = wrong direction for FK in child table → use @ManyToOne
- @JoinColumn(name = "x") not @Join(column = "x")
- BigDecimal needed for DECIMAL columns, not double
- spring-boot-starter-webmvc valid in Spring Boot 4.x
- JpaConfig with @EnableJpaAuditing enables @CreatedDate
- PostgreSQL container port 5434 (5433 conflicted)
- Flyway repair updates checksums but not column types
- flyway:clean drops all tables (use with caution)
- BIGSERIAL creates BIGINT column + sequence for PKs
- BIGINT for FKs (not BIGSERIAL) - just stores reference value
- Lombok requires annotation processing enabled in IntelliJ
