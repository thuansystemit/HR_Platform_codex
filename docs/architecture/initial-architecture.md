# Initial Architecture

## Architecture Goals

- Keep the MVP simple enough to implement quickly.
- Preserve clear domain boundaries for employee, leave, document, recruitment, RBAC, and audit modules.
- Isolate CV extraction in a Python service because parsing libraries and ML/NLP tooling are Python-friendly.
- Ensure the HR backend remains the source of truth for identity, authorization, candidate records, and audit.
- Support future extraction into independent services if scale or ownership requires it.

## Proposed MVP Architecture

```text
Web UI
  |
  v
HR Backend API
  |-- Auth and RBAC
  |-- Employee Management
  |-- Leave Management
  |-- Document Management
  |-- Candidate Category Management
  |-- Candidate Profile Management
  |-- Audit Logging
  |
  |--> Relational Database
  |--> Local File Storage
  |--> Job Queue
          |
          v
    Python CV Parser Service
          |
          v
    Parser Result Callback/API
```

## Components

| Component | Responsibility |
| --- | --- |
| Web UI | HR, manager, employee, recruiter, and interviewer workflows. |
| HR Backend API | Business rules, authorization, persistence, workflow, parser orchestration. |
| Relational Database | Employee data, candidate metadata, extracted profiles, RBAC, workflow, audit logs. |
| Local File Storage | Original CV files and employee documents for MVP. |
| Job Queue | Asynchronous parser jobs and retry handling. |
| Python CV Parser Service | Extract text and structured candidate data from uploaded CV files. |
| Notification Service | Future email or in-app notifications for approvals and parser failures. |

## Domain Modules

| Module | Main Entities |
| --- | --- |
| Identity and Access | User, Role, Permission, CategoryPermission |
| Employee Management | EmployeeProfile, Department, Position, EmploymentStatus |
| Leave Management | LeaveType, LeaveBalance, LeaveRequest, ApprovalDecision |
| Document Management | Document, DocumentCategory, DocumentVersion |
| Recruitment | Candidate, CandidateCategory, CandidateCV, CandidateAssignment, CandidateNote |
| CV Parsing | ParserJob, ParserResult, ExtractedSkill, ExtractedExperience, ExtractedEducation |
| Audit | AuditEvent |

## Key Flows

### CV Upload And Parse

1. User uploads CV into a category.
2. Backend checks `CV_UPLOAD` for the selected category.
3. Backend validates file type and size.
4. Backend stores original file in local file storage.
5. Backend creates candidate CV record with status `uploaded`.
6. Backend enqueues parser job and changes status to `queued`.
7. Python parser consumes job and extracts structured data.
8. Parser returns result to backend through authenticated callback or internal API.
9. Backend stores extracted data and changes status to `parsed` or `needs_review`.
10. Authorized user reviews and corrects extracted profile.

### Candidate Search

1. User submits search filters.
2. Backend computes accessible category IDs and assignment scope.
3. Backend searches candidate records using permission constraints.
4. Backend returns only permitted fields and actions.

### Employee Leave Approval

1. Employee submits leave request.
2. Backend identifies approver from manager relationship.
3. Manager approves or rejects.
4. Backend updates request status and leave balance where applicable.
5. Audit event is recorded.

## Integration Points

| Integration | MVP Status |
| --- | --- |
| SSO / Identity Provider | Optional later integration. |
| Payroll | Out of MVP; design should expose employee and leave data APIs. |
| Email / Calendar | Optional later notification and leave calendar integration. |
| Malware Scanner | Required before production CV/document processing. |
| Search Engine | Database search in MVP; OpenSearch or Elasticsearch later. |
| S3-compatible Storage | Out of MVP; possible future replacement for local file storage. |

## Architecture Risks

| ID | Risk | Mitigation |
| --- | --- | --- |
| AR-001 | RBAC mistakes could expose sensitive CV or employee data. | Centralize authorization checks and create security tests for every protected action. |
| AR-002 | CV parsing quality may be inconsistent across file formats. | Preserve original file, expose confidence score, require human review. |
| AR-003 | Parser service may access files beyond its job scope. | Use short-lived object access or backend-mediated file retrieval. |
| AR-004 | Candidate search may become slow as data grows. | Start with indexed database fields and plan search engine migration. |
| AR-005 | Audit logs may become incomplete if implemented ad hoc. | Define shared audit service in backend architecture. |
