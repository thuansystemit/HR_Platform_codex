# Implementation Roadmap

## Delivery Principles

- Build requirements and architecture first.
- Apply the Agile implementation process before starting coding.
- Implement vertical slices that include backend, frontend, test, and security evidence.
- Keep authorization centralized and tested before exposing sensitive records.
- Preserve original files and audit events from the first CV workflow.

## Required Process

Implementation must follow [Agile Implementation Process](agile-implementation-process.md).

No story should enter implementation until it satisfies Definition of Ready. No story should be accepted as complete until it satisfies Definition of Done.

## MVP Milestones

| Milestone | Scope | Exit Criteria |
| --- | --- | --- |
| M1 Foundation | Project setup, auth shell, user/role model, audit base. | Authenticated users, role permissions, audit event creation. |
| M2 Employee Core | Employee profile, department, manager relationship. | HR can manage employees; employees can view own profile. |
| M3 Leave Workflow | Leave request and manager approval. | Employee submits leave; manager approves/rejects; audit exists. |
| M4 Document Storage | Employee document upload and secure access. | HR uploads docs; access is permission checked. |
| M5 Candidate Categories And RBAC | Candidate category CRUD and category permission matrix. | Restricted categories are hidden and direct access denied. |
| M6 CV Upload | CV upload, validation, storage, candidate record creation. | Authorized recruiter uploads PDF/DOCX into permitted category. |
| M7 Python Parser Service | Queue, parser worker, extraction result callback. | Uploaded CV reaches parsed/failed status asynchronously. |
| M8 Candidate Search And Review | Search, extracted profile review, shortlist basics. | Authorized users find and review candidates by category and skill. |
| M9 Hardening | Security tests, parser failure tests, audit review. | MVP quality and security gates passed. |

## Engineering Task Themes

| Theme | Tasks |
| --- | --- |
| Backend | Domain models, APIs, permission evaluator, audit service, parser job orchestration. |
| Frontend | HR dashboards, employee forms, leave flows, category permissions UI, CV upload and review UI. |
| Parser | Python service, extraction pipeline, schema validation, retry-safe callbacks. |
| Infrastructure | Database, local file storage, queue, service configuration, environment secrets. |
| QA | Requirement traceability, automated tests, manual exploratory test cases. |
| Security | Threat model validation, access-control tests, upload scanning, secrets review. |

## Readiness Before Coding

- Confirm technology stack.
- Approve MVP scope.
- Confirm privacy region and retention policy.
- Decide whether the platform is single-company or multi-tenant.
- Decide first identity provider strategy.
- Approve category RBAC model.
