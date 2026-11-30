# CookBook API

REST API for the [CookBook](https://github.com/AlanAmaral4/CookBook) front-end: recipes, user login with
JWT, favorites and ratings. Built as coursework for the Web Development 2 class.

## Stack

- Kotlin 2.3 and Java 25
- Spring Boot 4.1 (Web MVC, Data JPA, Validation, Security)
- MySQL 8.4, with the schema managed by Flyway
- JWT authentication (jjwt) and BCrypt password hashing
- Maven (through the `./mvnw` wrapper)

## Running locally

Requirements: JDK 25 and Docker.

1. Create the local secret files from the examples and fill in your own values:

   ```bash
   cp .env.example .env
   cp application-local.properties.example application-local.properties
   ```

   - `.env`: passwords for the MySQL container (`DB_PASSWORD`, `DB_ROOT_PASSWORD`).
   - `application-local.properties`: `spring.datasource.password` (the same value as `DB_PASSWORD`) and
     `jwt.secret` (a random string of at least 32 bytes).

   Both files are ignored by Git.

2. Start MySQL:

   ```bash
   docker compose up -d
   ```

3. Start the API with the `local` profile (it reads `application-local.properties`):

   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=local
   ```

   Flyway creates the tables and the test users on the first run. The API listens on
   `http://localhost:8080`.

The front-end must be served from `http://127.0.0.1:5500` (for example with VS Code's Live Server), the
only origin allowed by CORS (`cors.allowed-origin` in `application.properties`).

## Test users

| E-mail | Password | Role |
|---|---|---|
| `dev@example.com` | `123456` | `ADMIN` |
| `user@example.com` | `123456` | `USUARIO` |

These users exist only for local testing.

## Authentication

Send `POST /login` with `{ "email": "...", "password": "..." }`. The response is `{ "token": "..." }`.
Use the token on the following requests:

```
Authorization: Bearer <token>
```

The token expires after 1 hour.

## Endpoints

| Method | Route | Access | Success |
|---|---|---|---|
| `POST` | `/login` | public | `200` with the token |
| `GET` | `/recipes` | public | `200` with all recipes |
| `GET` | `/recipes/{id}` | public | `200` |
| `POST` | `/recipes` | logged in (the author comes from the token) | `201` with `Location` |
| `PUT` | `/recipes/{id}` | the recipe's author or `ADMIN` | `200` |
| `DELETE` | `/recipes/{id}` | the recipe's author or `ADMIN` | `204` |
| `PUT` | `/recipes/{id}/favorite` | logged in | `204` (idempotent) |
| `DELETE` | `/recipes/{id}/favorite` | logged in | `204` |
| `GET` | `/recipes/favorites` | logged in | `200` with the user's favorites |
| `PUT` | `/recipes/{id}/rating` | logged in, except the recipe's author | `204` |

Recipe body (`POST` and `PUT /recipes/{id}`):

```json
{
  "title": "Pastel de Queijo",
  "type": "Brasileira",
  "ingredients": "Massa de pastel, queijo",
  "instructions": "Monte o pastel e frite em óleo quente."
}
```

Rating body: `{ "rating": 4 }`, from 1 to 5. Rating the same recipe again replaces the previous rating.
Each recipe in the responses includes `averageRating` (`null` when there are no ratings) and
`ratingCount`.

Deleting a recipe also deletes its favorites and ratings.

### Errors

Errors follow the `ProblemDetail` format (RFC 9457):

| Status | When |
|---|---|
| `400` | invalid body or field (validation errors are listed in `errors`) |
| `401` | missing, invalid or expired token; wrong e-mail or password on login |
| `403` | editing or deleting someone else's recipe; rating your own recipe |
| `404` | recipe not found |
| `409` | the operation conflicts with existing data |

## Known limitations

- There is no sign-up route: users are created by Flyway migrations.
- `GET /recipes` has no pagination or server-side filters; the front-end filters the list.
- There is no route to remove a rating.
- There is no refresh token: after 1 hour the user has to log in again.
- No automated tests yet; the routes were tested with Postman and `curl`.
