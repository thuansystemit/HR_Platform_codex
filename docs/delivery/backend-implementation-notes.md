# Backend Implementation Notes

## Current Slice

M1 Foundation has started with IAM and audit service foundations.

## Implemented

| Area | Output |
| --- | --- |
| IAM schema | Users, roles, permissions, user roles, role permissions. |
| IAM seed data | MVP roles and baseline permissions from the RBAC matrix. |
| Permission evaluation | Role-based permission evaluator for global permissions. |
| IAM query API | Read endpoints for users, roles, permissions, and user permission codes. |
| Audit persistence | Audit event entity, repository, and service. |
| Security | Method-level security enabled. |
| Tests | Permission evaluator and audit service tests. |

## Not Yet Implemented

- Local login/JWT authentication.
- Category-scoped RBAC tables and evaluator.
- Employee domain services.
- Document local file storage service.
- Candidate category and CV services.
- Redis Stream parser producer/consumer.

## Traceability

| Implementation | Requirement |
| --- | --- |
| Role and permission schema | FR-AUTH-002, FR-AUTH-003 |
| Permission evaluator | FR-AUTH-003 |
| CV permission codes | RBAC candidate CV actions |
| Audit service | FR-AUTH-005, SEC-009 |
| Method security | NFR-SEC-001 |

## Next Backend Slice

Recommended next slice:

1. Local authentication and JWT/session model.
2. Category RBAC schema and evaluator.
3. Candidate category CRUD guarded by category-management permission.
4. Audit events for IAM/category permission changes.

