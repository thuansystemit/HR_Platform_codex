# Context Handoff Package

## From Agent

Business Analyst Agent

## To Agent

Solution Architect Agent

## Objective

Create an initial architecture that satisfies the HR Platform MVP requirements, especially secure candidate CV category access and asynchronous Python CV extraction.

## Scope

In scope:
- Initial component architecture.
- Domain module boundaries.
- Data model draft.
- CV parser service architecture.
- Security and privacy architecture considerations.
- Initial ADR.

Out of scope:
- Final technology stack selection.
- Infrastructure provisioning.
- Detailed API specification.
- Production deployment plan.

## Required Context

- Product brief: `docs/product/product-brief.md`.
- Requirements specification: `docs/requirements/requirements-specification.md`.
- User stories: `docs/requirements/user-stories.md`.
- RBAC matrix: `docs/requirements/rbac-matrix.md`.
- Security and privacy requirements: `docs/security/security-privacy-requirements.md`.

## Decisions

- Backend owns authorization and audit.
- Python parser service is separate from the core HR backend.
- Candidate category permissions are evaluated for every CV action.
- Original CV files are stored in local file storage for MVP and are not modified.
- Parser output requires confidence score and human review path.

## Assumptions

- MVP can start with database search.
- Search engine can be introduced later.
- Queue-based async processing is acceptable.
- Parser receives job-scoped file access.

## Constraints

- Do not introduce new technology without justification.
- Architecture must support audit and security review.
- Parser service must not own business permissions.
- File access must not be public.

## Risks And Blockers

| Risk | Impact | Owner |
| --- | --- | --- |
| RBAC implementation complexity. | Sensitive candidate data exposure if wrong. | Solution Architect |
| Parser extraction quality. | Candidate data may be inaccurate. | Tech Lead |
| Malware scanning not selected. | Upload workflow may not be production ready. | Security Agent |

## Open Questions

- Which backend stack should be used?
- Which database and local file storage root should be used?
- What Redis stream, consumer group, retry, and dead-letter naming should be used?
- Is SSO required for MVP?
- What file size limits should apply to CV uploads?

## Expected Output

- Initial architecture document.
- Data model draft.
- CV parser service design.
- ADR for architecture choice.
- Technical risk assessment.

## Next Action

Solution Architect Agent reviews and refines `docs/architecture/initial-architecture.md`, `docs/architecture/data-model.md`, `docs/architecture/cv-parser-service.md`, and `docs/architecture/adr/0001-modular-monolith-with-python-cv-parser.md`.
