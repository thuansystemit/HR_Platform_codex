# Test Strategy

## Test Objectives

- Validate that core HR workflows satisfy user stories.
- Prove RBAC and category-scoped authorization behave correctly.
- Verify CV upload and parser workflows are reliable and recoverable.
- Confirm sensitive operations produce audit evidence.

## Test Levels

| Level | Coverage |
| --- | --- |
| Unit Tests | Domain rules, permission evaluator, parser result validation, leave calculations. |
| Integration Tests | Backend API with database, file storage abstraction, queue, parser callback. |
| End-to-End Tests | Employee leave, HR document upload, recruiter CV upload, candidate search. |
| Security Tests | Unauthorized access, category permission boundaries, file access controls. |
| Parser Tests | PDF/DOCX extraction samples, failure handling, low-confidence output. |

## Critical Test Scenarios

| ID | Scenario | Requirement Trace |
| --- | --- | --- |
| TS-001 | Employee can view own profile but cannot view restricted profile of another employee. | FR-AUTH-003, FR-EMP-002 |
| TS-002 | Manager can approve direct-report leave but not unrelated employee leave. | FR-LEAVE-002 |
| TS-003 | Recruiter can upload CV only to permitted category. | FR-CV-001, RBAC-001 |
| TS-004 | Unauthorized user cannot see candidate metadata in restricted category. | FR-SEARCH-002, RBAC-002 |
| TS-005 | CV upload creates original file record and queued parser job. | FR-CV-004, FR-PARSE-001 |
| TS-006 | Parser failure changes status and allows authorized retry. | FR-PARSE-006 |
| TS-007 | User with view permission but no download permission cannot download CV file. | RBAC-006 |
| TS-008 | Moving CV requires permission on source and target categories. | BR-005, RBAC-005 |
| TS-009 | Sensitive actions create audit events. | FR-AUTH-005, SEC-009 |
| TS-010 | Parser callback with invalid service authentication is rejected. | SEC-010 |

## Acceptance Gate

Implementation should not be considered MVP-ready unless:
- All Must requirements have mapped tests.
- Critical RBAC negative tests pass.
- CV upload and parser happy path pass.
- Parser failure path pass.
- Audit evidence exists for sensitive workflows.
- Security review has no unresolved critical findings.
