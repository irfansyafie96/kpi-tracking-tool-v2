# Active Context

## Current Work Focus

Backend scaffold complete. JPA entities and Flyway migrations created. Next: application.properties config and test build.

## Recent Changes

- 2026-04-28: Created 8 JPA entity classes (Role, Users, MetricKRA, Metrics, Projects, ProjectMembers, Evaluation, EvaluationDetails)
- 2026-04-28: Created JpaConfig with @EnableJpaAuditing
- 2026-04-28: Created Flyway migration files V1-V9
- 2026-04-28: Spring Boot 4.0.6 project scaffolded via Spring Initializr
- 2026-04-28: PostgreSQL container running on port 5434 via Docker
- 2026-04-27: Memory bank updated with new requirements (login, custom roles, Master Setup)

## Next Steps

1. Update application.properties with DB/JPA/Flyway config
2. Test build: `./mvnw clean compile`
3. Verify Flyway migrations run on startup
4. Implement Spring Security + JWT auth
5. Implement repository interfaces
6. Implement service layer
7. Implement REST controllers

## Active Decisions

| Decision | Rationale |
|----------|-----------|
| Spring Boot 4.0.6 | User preference |
| JPA Auditing (@CreatedDate) | Centralized timestamp handling, no @PrePersist per entity |
| Flyway for migrations | Version-controlled schema, team collaboration |
| @ManyToOne for FK relationships | Proper JPA relationship mapping |
| Denormalized evaluation_details | Historical snapshot of KRA/metric names |
| BigDecimal for weight/score | Precision for decimal calculations |

## Patterns & Preferences

- RESTful API design
- Role-based route protection in React
- JWT token attached to all API requests
- KRA grouping in UI loaded dynamically from DB
- Entity naming: plural class names (Users, Projects, Metrics)
- Java camelCase for fields, @Column maps to snake_case in DB
- Unused imports removed (e.g., LocalDateTime in MetricKRA)

## Learnings & Insights

- @OneToMany = wrong direction for FK in child table → use @ManyToOne
- @JoinColumn(name = "x") not @Join(column = "x")
- BigDecimal needed for DECIMAL columns, not double
- spring-boot-starter-webmvc is valid in Spring Boot 4.x (renamed from spring-boot-starter-web)
- JpaConfig with @EnableJpaAuditing enables @CreatedDate across all entities
- PostgreSQL container port 5434 (5433 conflicted with other project)
