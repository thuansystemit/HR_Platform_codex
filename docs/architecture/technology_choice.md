# Technology Choice

## Purpose

This document proposes the initial technology stack for the HR Platform MVP. The choices prioritize enterprise maintainability, secure HR data handling, clear domain boundaries, and practical delivery speed.

## Recommended Stack

| Layer | Choice | Reason |
| --- | --- | --- |
| Frontend | Angular | Strong fit for enterprise admin applications, forms, routing, guards, and structured modules. |
| Backend API | Java 21 + Spring Boot | Mature enterprise platform, strong security ecosystem, maintainable domain services, good integration support. |
| Database | PostgreSQL | Reliable relational model, strong indexing, JSON support for parser results, full-text search for MVP. |
| Database Migration | Flyway | Simple versioned schema migration aligned with Spring Boot. |
| File Storage | Local filesystem storage | Store document/CV files locally for MVP without keeping files in the database. |
| Queue | Redis Streams | Async CV parsing, retry tracking, and simple local operation for MVP. |
| CV Parser Service | Python + FastAPI worker | Python ecosystem is better for PDF/DOCX parsing and later NLP enhancement. |
| Parser Validation | Pydantic | Strong schema validation for parser input/output contracts. |
| Authentication | Spring Security with JWT/session cookie; SSO later | Keeps MVP manageable while allowing Microsoft Entra ID, Google Workspace, or Okta later. |
| Authorization | Backend-owned RBAC and category permission evaluator | Required to protect employee documents and candidate CV categories. |
| Frontend UI | Angular Material or Bootstrap-based internal design system | Faster enterprise UI delivery with accessible form/table/dialog components. |
| Testing | JUnit, Testcontainers, Pytest, frontend component/e2e tests | Covers backend rules, database behavior, parser behavior, and user workflows. |
| Observability | Structured logs, health checks, metrics endpoint | Required for parser jobs, upload failures, queue failures, and security audit support. |
| Deployment | Docker Compose for local; Kubernetes-ready containers later | Supports local development now and production hardening later. |

## Architecture Fit

The recommended stack supports ADR-0001: a modular backend application with a separate Python CV Parser Service.

```text
Angular Web UI
  |
  v
Spring Boot HR Backend
  |-- PostgreSQL
  |-- Local File Storage
  |-- Redis Streams
          |
          v
Python FastAPI CV Parser Worker
```

## Backend Choice

### Selected: Java 21 + Spring Boot

Why:
- Strong fit for enterprise HR systems.
- Mature security model through Spring Security.
- Good support for REST APIs, validation, transactions, persistence, migrations, and testing.
- Easier to keep authorization, audit, and business workflows centralized.
- Java 21 gives long-term support and modern language/runtime improvements.

Expected backend modules:
- Identity and access.
- Employee management.
- Leave management.
- Document management.
- Candidate category management.
- Candidate profile and CV management.
- Parser job orchestration.
- Audit logging.

## Frontend Choice

### Selected: Angular

Why:
- Good fit for dense HR admin workflows.
- Clear module boundaries for employee, leave, document, recruitment, roles, and settings areas.
- Built-in routing and route guards.
- Strong typed forms and validation.
- Works well for table-heavy, form-heavy internal platforms.

## Database Choice

### Selected: PostgreSQL

Why:
- HR and recruitment data is relational.
- Category RBAC and audit records need strong consistency.
- Supports indexed search for MVP candidate search.
- JSONB can store parser result snapshots while normalized fields support search and reporting.

Recommended approach:
- Store business records in normalized tables.
- Store parser raw result JSON in `ParserResult.result_json`.
- Store searchable candidate fields in normalized candidate tables.
- Use Flyway for all schema changes.

## File Storage Choice

### Selected For MVP: Local Filesystem Storage

Why:
- Original CVs and employee documents should not be stored as database blobs.
- Local storage is simpler for the first implementation and local operation.
- It avoids external storage dependencies while the product model is still being validated.
- The backend can still use a storage abstraction so S3-compatible storage can be added later.

Required controls:
- Store files outside the public web root.
- Serve files only through backend endpoints after authorization.
- Store checksum, content type, size, and local storage path/key in PostgreSQL.
- Prevent path traversal by generating server-owned storage names.
- Keep original filenames as metadata only, not as trusted filesystem paths.
- Back up the local storage directory together with the database.

Future option:
- Add S3-compatible storage when production scale, distributed deployment, lifecycle policies, or managed encryption require it.

## Queue Choice

### Selected: Redis Streams

Why:
- The team wants simple local setup.
- Job throughput is modest.
- Redis can also support cache, short-lived authorization cache, and idempotency if needed.
- Redis Streams supports consumer groups for parser workers.
- Dead-letter behavior can be implemented with a failed-job stream and retry counters.

Required queue behavior:
- Parser jobs must be durable enough for MVP restart scenarios.
- Parser workers must process jobs idempotently.
- Failed jobs must keep error code, error message, and attempt count.
- Jobs that exceed retry limit must move to a failed/dead-letter stream.

## Python Parser Choice

### Selected: Python + FastAPI worker

Why:
- Python has better document extraction and NLP tooling.
- The parser can evolve independently from the HR backend.
- FastAPI and Pydantic provide clear typed contracts for parser callbacks and health endpoints.

Candidate libraries:

| Need | Library |
| --- | --- |
| PDF extraction | `pypdf` or `pdfplumber` |
| DOCX extraction | `python-docx` |
| Schema validation | `pydantic` |
| API/health endpoints | `FastAPI` |
| Worker runtime | Queue consumer, Celery, or RQ depending on selected queue |
| Future NLP | spaCy |

## Search Choice

### MVP: PostgreSQL Search

Use PostgreSQL indexed columns and full-text search for initial candidate search.

Move to OpenSearch or Elasticsearch later if:
- Candidate volume grows significantly.
- Ranking and fuzzy matching become important.
- Skill-based search needs more advanced scoring.
- Cross-field search performance becomes weak.

## Security Technology Choices

| Concern | Choice |
| --- | --- |
| API protection | Spring Security |
| Password hashing if local auth exists | BCrypt or Argon2 |
| Service-to-service parser auth | Internal API key or signed service token for MVP |
| Secrets | Environment variables locally; managed secret store in production |
| File malware scanning | ClamAV for MVP/local, managed scanner in production if available |
| Audit logging | Backend audit service writing append-only audit events |

## Local Development Stack

Recommended local services:
- Angular dev server.
- Spring Boot backend.
- PostgreSQL.
- Local file storage directory.
- Redis.
- Python parser worker.
- Optional ClamAV container.

Example local composition:

```text
frontend
backend
postgres
local-storage
redis
cv-parser
clamav
```

## Deferred Choices

| Decision | Deferred Until |
| --- | --- |
| SSO provider | Product confirms enterprise identity provider. |
| Payroll integration | Payroll scope is approved. |
| OpenSearch/Elasticsearch | PostgreSQL search no longer satisfies search requirements. |
| Kubernetes deployment | Production infrastructure requirements are known. |
| Advanced AI/NLP parsing | Basic deterministic parser is validated and data quality gaps are known. |

## Decision Summary

Recommended MVP stack:

- Angular frontend.
- Java 21 Spring Boot backend.
- PostgreSQL database.
- Flyway migrations.
- Local filesystem storage for documents and CVs.
- Redis Streams for parser queue.
- Python FastAPI CV Parser Service.
- Pydantic parser contracts.
- PostgreSQL search first.
- Docker Compose for local development.

## Open Questions

| ID | Question | Owner |
| --- | --- | --- |
| TQ-001 | What Redis persistence and retry policy should be used for parser jobs? | Solution Architect |
| TQ-002 | Which UI component library should be used: Angular Material or Bootstrap-based internal components? | Frontend Engineer |
| TQ-003 | Is SSO required in MVP or can local auth/JWT be used first? | Product Owner |
| TQ-004 | What local storage root and backup policy should be used for MVP? | DevOps Agent |
| TQ-005 | Is ClamAV acceptable for MVP malware scanning? | Security Agent |
