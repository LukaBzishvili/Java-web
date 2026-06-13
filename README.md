# Movie Library

Spring Boot movie library built with Java 17, Thymeleaf, Spring Data JPA, H2,
Spring Security, caching, Actuator, and async execution.

## Run locally

```powershell
.\mvnw.cmd spring-boot:run
```

Open `http://localhost:8080`.

## Authentication

The application uses HTTP Basic authentication with BCrypt-encoded passwords.

| User | Password | Roles |
|---|---|---|
| `user` | `user123` | `USER` |
| `admin` | `admin123` | `USER`, `ADMIN` |

Browsing movies is public. Opening or submitting the add-movie form requires
the `ADMIN` role.

## Localization

Use the language links in the application or add one of these parameters:

- `?lang=en` for English
- `?lang=ka` for Georgian

Messages are stored in `messages.properties` and `messages_ka.properties`.

## Added course requirements

- Week 7: JUnit 5 unit tests with Mockito
- Week 8: Spring Security Basic Auth, roles, and BCrypt
- Week 9: Thymeleaf message expressions and runtime locale switching
- Week 10: `@Cacheable` movie listing and `@CacheEvict` on save
- Week 11: public Actuator health endpoint at `GET /health`
- Week 12: `@Async` movie-created notification
- Week 14: Dockerfile and Docker Compose deployment

## Test

```powershell
.\mvnw.cmd test
```

## Docker

```powershell
docker compose up --build
```

The Compose configuration persists the production H2 database, uploaded
posters, and application logs in named volumes.
