# Context Handoff Package

## From Agent

Solution Architect Agent

## To Agent

Tech Lead Agent, Backend Engineer Agent, Java Developer Agent

## Objective

Start the HR Platform backend implementation structure using the approved architecture and technology choices.

## Scope

In scope:
- Spring Boot backend skeleton.
- Modular package structure.
- Baseline Maven configuration.
- Local file storage and Redis Streams configuration properties.
- Health endpoint.
- Error response foundation.
- Security shell.
- Flyway migration baseline.
- Basic test skeleton.

Out of scope:
- Full authentication implementation.
- Employee, leave, document, candidate, and parser feature implementation.
- Production deployment.
- Frontend implementation.

## Required Context

- Technology choice: `docs/architecture/technology_choice.md`.
- Initial architecture: `docs/architecture/initial-architecture.md`.
- Data model: `docs/architecture/data-model.md`.
- Agile implementation process: `docs/delivery/agile-implementation-process.md`.
- Implementation roadmap: `docs/delivery/implementation-roadmap.md`.
- Security requirements: `docs/security/security-privacy-requirements.md`.

## Decisions

- Backend uses Java 21 and Spring Boot.
- Backend uses Maven.
- Backend package root is `com.hrportal`.
- PostgreSQL is the target database.
- Flyway owns database migrations.
- Redis Streams is the selected async parser queue.
- Local filesystem storage is selected for MVP file storage.
- Spring Security is included from the start.

## Assumptions

- Backend implementation starts with M1 Foundation.
- Local authentication or SSO-ready authentication details will be refined in the IAM slice.
- The initial backend skeleton should compile before feature development.
- PostgreSQL and Redis will be provided through local services in a later infrastructure step.

## Constraints

- Do not implement feature behavior without approved requirements and acceptance criteria.
- Do not bypass server-side authorization for protected APIs.
- Do not commit secrets.
- Java and Maven builds must use the required toolchain paths.

## Risks And Blockers

| Risk | Impact | Owner |
| --- | --- | --- |
| Authentication MVP behavior is not finalized. | IAM implementation may need rework. | Product Owner / Solution Architect |
| Local database and Redis runtime are not configured yet. | Full integration tests cannot run against real services yet. | DevOps Agent |
| Category RBAC evaluator is not implemented yet. | Candidate CV APIs must wait for authorization foundation. | Tech Lead |

## Open Questions

- Should MVP use username/password login first, or prepare SSO from the first slice?
- What local storage root should be used outside development?
- What Redis persistence settings should be used locally and in production?
- What package naming convention should be used inside each domain: controller/service/repository/entity or feature/use-case oriented?

## Expected Output

- Compileable backend skeleton.
- Backend structure documentation.
- Build/test evidence.
- Follow-up task list for M1 Foundation.

## Next Action

Tech Lead Agent should break M1 Foundation into engineering tasks, starting with IAM schema, audit service, permission evaluator, and authentication behavior.

