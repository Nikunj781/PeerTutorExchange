# Peer Tutoring Exchange

A Spring Boot REST API for tutor profiles and tutoring listings. This project extends the Lab 02 API with Lab 03 validation, database pagination, and structured error responses.

## Setup

Use Java 17 or later and PostgreSQL. Create a database named `peer_tutoring_exchange`. Copy `.env.example` to `.env` and set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` for your PostgreSQL instance. The same values can be supplied as environment variables. Hibernate updates the database schema when the application starts.

Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

## Endpoints

### Tutor profile(s)

| Method | Path | Request |
| --- | --- | --- |
| POST | `/api/profiles` | `TutorProfileCreateRequest` |
| GET | `/api/profiles` | â€” |
| GET | `/api/profiles/{id}` | â€” |
| PUT | `/api/profiles/{id}` | `TutorProfileReplaceRequest` |
| PATCH | `/api/profiles/{id}` | `TutorProfilePatchRequest` |
| GET | `/api/profiles/search?tag=java` | â€” |

Profile request fields: `name`, `email`, `bio`, `tags`.

### Tutoring listings

| Method | Path | Request |
| --- | --- | --- |
| POST | `/api/listings` | `TutoringOfferCreateRequest` |
| GET | `/api/listings` | â€” |
| GET | `/api/listings/{id}` | â€” |
| PUT | `/api/listings/{id}` | `TutoringOfferReplaceRequest` |
| PATCH | `/api/listings/{id}` | `TutoringOfferPatchRequest` |
| GET | `/api/listings/search?tag=collections` | â€” |
| GET | `/api/listings/by-owner/{ownerId}` | â€” |

Listing request fields: `title`, `description`, `tags`, `ownerId`.

Create endpoints return `201`; successful reads and updates return `200`. List and search endpoints return an empty array when no records match. Invalid request bodies return `400`; missing records and owners return `404`; an already-used profile email returns `409`.

## DTO decisions

Each resource has separate create, replace, patch, and response DTOs. The APIs return response DTOs and do not serialize entities. PUT requires all editable fields. PATCH applies only non-null fields; omitted fields and explicit JSON `null` both leave the stored value unchanged. Send an empty string to clear a bio and an empty array to clear tags. Generated IDs are excluded from write DTOs.

Tags are persisted as JPA element collections and searched by exact full tag, without case sensitivity. Each listing has a required many-to-one relationship to an existing tutor profile.

## Verification results

- `mvnw.cmd clean compile -DskipTests` compiled all 31 main source files.
- `mvnw.cmd test` passed both the Spring application context test and the simulated safe-500 handler test (2 tests, 0 failures).
- API behavior examples are in `requests.http`; run them against a configured local database to verify response payloads and status codes.

## Request checklist

The `requests.http` file contains sample CRUD, search, pagination, and validation requests. Update the example IDs to match records in your database before running owner and update requests.

## Pagination and validation

Collection endpoints accept `page` (zero-based, default `0`) and `size` (default `10`, from `1` to `100`). Responses contain `content`, `page`, `size`, `totalElements`, `totalPages`, `first`, and `last`. Results are ordered by generated ID ascending and an out-of-range page returns `200` with empty content and the matching totals.

Profile names and listing titles must be 2 to 100 characters after trimming. Emails must be valid and at most 254 characters. Bios and listing descriptions must be 5 to 1000 characters after trimming. Tags are required arrays with up to 10 nonblank values, each 1 to 40 characters after trimming. PATCH accepts `{}` as a no-op, preserves omitted fields, rejects explicitly supplied `null`, and accepts `[]` to clear tags. Invalid requests return a structured `400` response with `status`, `message`, `path`, and `errors`.
