# Tech Context

## Stack

| Layer | Technology | Version |
|-------|------------|---------|
| Frontend | React | 18+ |
| Backend | Spring Boot | 3.x |
| Database | PostgreSQL | 15+ |
| Build | Vite | latest |
| Package Manager | npm | latest |
| Auth | JWT (jjwt library) | latest |
| Password Hashing | BCrypt | Spring Security |

## Dependencies

### Frontend
- react
- react-dom
- react-router-dom (routing)
- recharts (dashboard charts)
- axios (API calls)

### Backend
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-boot-starter-security
- postgresql driver
- jjwt-api, jjwt-impl, jjwt-jackson (JWT handling)
- lombok

## Dev Setup

```bash
# Frontend
cd frontend
npm install
npm run dev

# Backend
cd backend
./mvnw spring-boot:run
```

## Database Config

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/kpi_tracking
spring.datasource.username=postgres
spring.datasource.password=password
```

## Environment Variables

- `DB_HOST` - PostgreSQL host
- `DB_PORT` - PostgreSQL port (default 5432)
- `DB_NAME` - Database name
- `DB_USER` - Database user
- `DB_PASS` - Database password
- `JWT_SECRET` - Secret key for JWT signing

## Tool Usage

- VS Code recommended
- DBeaver for DB browsing
- Postman for API testing
