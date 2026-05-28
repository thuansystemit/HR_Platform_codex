# Context Handoff Package

## From Agent

Product Owner Agent

## To Agent

Business Analyst Agent

## Objective

Convert the HR Platform product idea into clear, testable requirements for employee management, leave management, document management, candidate CV category management, category-level RBAC, and Python CV extraction.

## Scope

In scope:
- HR Platform MVP requirements.
- Candidate CV management requirements.
- Category RBAC model.
- Python parser service behavior.
- Non-functional, security, and privacy requirements.

Out of scope:
- Payroll processing implementation.
- Full applicant tracking system.
- External candidate portal.
- Performance review and attendance modules for MVP.

## Required Context

- User requested HR Platform analysis.
- User added candidate CV category management with category RBAC.
- User requested upload CV by category.
- User requested Python service for CV extraction.
- Product brief: `docs/product/product-brief.md`.

## Decisions

- Candidate CV management is part of the recruitment module.
- Category-level RBAC is mandatory for candidate CV access.
- CV parsing runs asynchronously through a Python service.
- The backend owns authorization; parser service owns extraction only.
- Original CV files are preserved unchanged.

## Assumptions

- First release is single-company, not multi-tenant.
- MVP supports PDF and DOCX CV files.
- Payroll is not in MVP.
- Candidate data is sensitive personal data.

## Constraints

- Requirements must be testable.
- Security requirements must be defined before implementation.
- Category RBAC must be represented as an explicit matrix.
- Sensitive data should not be copied into handoff packages.

## Risks And Blockers

| Risk | Impact | Owner |
| --- | --- | --- |
| Privacy region is not confirmed. | Retention and consent requirements may change. | Product Owner |
| Candidate multi-category rule is undecided. | Data model and RBAC behavior may change. | Product Owner |
| Identity provider is undecided. | Auth implementation approach may change. | Solution Architect |

## Open Questions

- Which legal/privacy region should be targeted first?
- Can one candidate belong to multiple categories?
- Can hiring managers upload CVs?
- Should interviewers view original CV files?
- Which identity provider should be integrated first?

## Expected Output

- Requirements specification.
- User stories and acceptance criteria.
- RBAC matrix.
- Non-functional requirements.
- Traceability from business goals to requirements.

## Next Action

Business Analyst Agent validates and refines `docs/requirements/requirements-specification.md`, `docs/requirements/user-stories.md`, and `docs/requirements/rbac-matrix.md` with the Product Owner.

