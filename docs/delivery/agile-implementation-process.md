# Agile Implementation Process

## Purpose

This document defines the Agile process that must be applied before and during HR Platform implementation. It works together with the AI Agentic SDLC controls so delivery remains iterative while requirements, architecture, security, testing, and release evidence stay traceable.

## Delivery Model

Use Scrum-style iterations with SDLC governance gates.

| Item | Standard |
| --- | --- |
| Sprint length | 1 week for early MVP delivery; adjust to 2 weeks if scope coordination becomes heavy. |
| Planning unit | Vertical slice with backend, frontend, data, test, and security impact considered together. |
| Backlog hierarchy | Product goal -> Epic -> Feature -> User story -> Engineering task -> Test case. |
| Delivery evidence | Requirement trace, implementation notes, test evidence, security notes, known risks. |
| Release model | Potentially shippable increment after each sprint, even if not deployed to production. |

## Agile Roles

| Role | Accountability |
| --- | --- |
| Product Owner Agent | Owns product goals, priority, acceptance decisions, and scope tradeoffs. |
| Business Analyst Agent | Owns requirement clarity, acceptance criteria, and traceability. |
| Scrum Master Agent | Owns delivery cadence, blocker visibility, Definition of Ready, and Definition of Done. |
| Solution Architect Agent | Owns architecture alignment and ADR updates. |
| Tech Lead Agent | Owns implementation plan, engineering task breakdown, and code quality. |
| QA Agent | Owns test strategy, acceptance verification, and regression confidence. |
| Security Agent | Owns security requirements, threat review, and risk acceptance recommendation. |

## Ceremonies

| Ceremony | Cadence | Output |
| --- | --- | --- |
| Backlog Refinement | Before sprint planning and as needed | Stories meet Definition of Ready or return for clarification. |
| Sprint Planning | Start of each sprint | Sprint goal, selected stories, owners, risks, dependencies. |
| Daily Checkpoint | Daily or per implementation session | Progress, blockers, changed assumptions, next action. |
| Technical Design Review | Before complex stories start | Design notes, ADR impact, implementation constraints. |
| QA/Security Review | During and before sprint close | Test results, security concerns, unresolved defects. |
| Sprint Review | End of sprint | Completed increment, acceptance decisions, feedback. |
| Retrospective | End of sprint | Process improvements and action items. |

## Workflow States

| State | Meaning |
| --- | --- |
| Idea | Product need exists but is not ready for analysis. |
| Analyzing | BA is clarifying requirements and acceptance criteria. |
| Ready For Architecture | Requirements are testable and scoped. |
| Ready For Implementation | Architecture, risks, and dependencies are clear enough to build. |
| In Progress | Engineering work has started. |
| Code Review | Implementation is complete and under review. |
| QA Review | Functional, regression, and risk-based tests are running. |
| Security Review | Security checks or risk acceptance are being completed. |
| Product Review | Product Owner validates business acceptance. |
| Done | Definition of Done is satisfied. |

## Definition Of Ready

A story or task may enter implementation only when:

- Business goal or epic trace is identified.
- User story and acceptance criteria are clear and testable.
- RBAC and data sensitivity impact are known.
- API, data model, and UI impact are identified.
- Dependencies and blockers are visible.
- Required architecture decision exists or no ADR is needed.
- Test approach is known.
- Security considerations are captured for sensitive data, files, parser jobs, or permissions.
- Product Owner priority is confirmed.

## Definition Of Done

A story or task is Done only when:

- Implementation satisfies approved acceptance criteria.
- Server-side authorization is implemented and tested where applicable.
- Category RBAC tests exist for candidate CV features where applicable.
- Audit events exist for sensitive actions where applicable.
- Unit and integration tests pass for changed behavior.
- Frontend behavior is verified for the target workflow where applicable.
- Parser jobs have happy-path and failure-path handling where applicable.
- Documentation is updated when requirements, architecture, APIs, or operations change.
- Security risks are resolved, documented, or formally accepted.
- Product Owner accepts the completed behavior.

## Backlog Slicing Rules

Prefer vertical slices that produce usable behavior.

Good slices:
- Login and current-user permission loading.
- Create employee profile with audit event.
- Submit leave request and manager approval.
- Create candidate category with category permission setup.
- Upload CV to permitted category and create queued parser job.
- Parser consumes Redis Stream job and stores extraction result.

Avoid slices that are too horizontal:
- Build all database tables without any workflow.
- Build all UI screens without backend behavior.
- Build parser logic without upload, queue, and failure handling.

## Sprint 0 Checklist

Before Sprint 1 implementation starts:

- Confirm technology choices in `docs/architecture/technology_choice.md`.
- Confirm local filesystem storage root and backup expectation.
- Confirm Redis Streams naming, consumer group, retry, and failed-stream policy.
- Confirm MVP scope in `docs/product/product-brief.md`.
- Review requirements in `docs/requirements/requirements-specification.md`.
- Review RBAC model in `docs/requirements/rbac-matrix.md`.
- Review security requirements in `docs/security/security-privacy-requirements.md`.
- Create engineering task breakdown for M1 Foundation.
- Create initial test cases for M1 Foundation.

## Sprint Planning Template

```md
# Sprint Plan

## Sprint Goal

<One clear outcome>

## Selected Scope

| Story | Requirement Trace | Owner | Notes |
| --- | --- | --- | --- |
| <Story ID> | <Requirement ID> | <Owner> | <Notes> |

## Dependencies

- <Dependency>

## Risks

- <Risk, impact, owner>

## Test Focus

- <Critical test area>

## Security Focus

- <Critical security area>

## Done Criteria

- <Sprint-level done criteria>
```

## Blocker Log Template

```md
# Blocker Log

| ID | Blocker | Impact | Owner | Status | Next Action |
| --- | --- | --- | --- | --- | --- |
| BLK-001 | <Description> | <Impact> | <Owner> | Open | <Next action> |
```

## Sprint 1 Recommendation

Sprint 1 should focus on `M1 Foundation` from the implementation roadmap:

- Project structure.
- Backend base application.
- Frontend shell.
- PostgreSQL schema migration baseline.
- Redis connectivity baseline.
- Local file storage configuration baseline.
- User, role, permission foundations.
- Audit event foundation.
- First authorization tests.

This creates the platform base required before employee, document, candidate, and CV parser workflows are implemented.

