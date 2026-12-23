# Peer Tutoring Exchange

A Spring Boot REST API for tutor profiles and tutoring listings. This project implements the Lab 02 requirements.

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
| GET | `/api/profiles` | — |
| GET | `/api/profiles/{id}` | — |
| PUT | `/api/profiles/{id}` | `TutorProfileReplaceRequest` |
| PATCH | `/api/profiles/{id}` | `TutorProfilePatchRequest` |
| GET | `/api/profiles/search?tag=java` | — |

Profile request fields: `name`, `email`, `bio`, `tags`.

### Tutoring listings

| Method | Path | Request |
| --- | --- | --- |
| POST | `/api/listings` | `TutoringOfferCreateRequest` |
| GET | `/api/listings` | — |
| GET | `/api/listings/{id}` | — |
| PUT | `/api/listings/{id}` | `TutoringOfferReplaceRequest` |
| PATCH | `/api/listings/{id}` | `TutoringOfferPatchRequest` |
| GET | `/api/listings/search?tag=collections` | — |
| GET | `/api/listings/by-owner/{ownerId}` | — |

Listing request fields: `title`, `description`, `tags`, `ownerId`.

Create endpoints return `201`; successful reads and updates return `200`. List and search endpoints return an empty array when no records match. Invalid request bodies return `400`; missing records and owners return `404`; an already-used profile email returns `409`.

## DTO decisions

Each resource has separate create, replace, patch, and response DTOs. The APIs return response DTOs and do not serialize entities. PUT requires all editable fields. PATCH applies only non-null fields; omitted fields and explicit JSON `null` both leave the stored value unchanged. Send an empty string to clear a bio and an empty array to clear tags. Generated IDs are excluded from write DTOs.

Tags are persisted as JPA element collections and searched by exact full tag, without case sensitivity. Each listing has a required many-to-one relationship to an existing tutor profile.

## Verification results

- `mvnw.cmd clean compile` compiled all 21 main source files successfully.
- The application started and connected to PostgreSQL 15 at `localhost:5432` using the `peer_tutoring_exchange` database. Hibernate created the required tables.
- The sample profile and listing were created and retrieved with their DTO fields.
- Mixed-case tag search and listing lookup by owner returned the expected records; an unmatched tag returned `200 []`.
- PUT and PATCH returned `200`. A PATCH with an explicit `null` left the existing value unchanged.
- Invalid profile input returned `400`, duplicate email returned `409`, and missing profile or owner returned `404`.
- Persistence after stopping and restarting the application has not yet been verified.

## Request checklist

The `requests.http` file contains the sample requests used for the checks above. After restarting the application, retrieve the sample profile and listing again to finish the persistence check.
