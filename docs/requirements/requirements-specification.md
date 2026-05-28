# HR Platform Requirements Specification

## Scope

This specification covers the MVP HR Platform including employee management, leave management, document management, approval workflows, candidate CV management, category-level RBAC, and asynchronous CV extraction.

## Functional Requirements

### Authentication And Access

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-AUTH-001 | The system shall authenticate users before allowing access to HR or candidate data. | Must |
| FR-AUTH-002 | The system shall support roles including Employee, Manager, HR Admin, Recruiter, Hiring Interviewer, and System Admin. | Must |
| FR-AUTH-003 | The system shall enforce role-based permissions for every protected action. | Must |
| FR-AUTH-004 | The system shall support category-scoped permissions for candidate CV categories. | Must |
| FR-AUTH-005 | The system shall record user access and administrative actions in an audit log. | Must |

### Employee Directory

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-EMP-001 | HR Admins shall create, update, deactivate, and view employee profiles. | Must |
| FR-EMP-002 | Employees shall view their own profile. | Must |
| FR-EMP-003 | Employees shall update permitted profile fields, subject to approval where configured. | Should |
| FR-EMP-004 | Managers shall view basic profiles for direct reports. | Must |
| FR-EMP-005 | The system shall store employee department, position, manager, employment status, location, and start date. | Must |

### Leave Management

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-LEAVE-001 | Employees shall submit leave requests with type, date range, duration, and reason. | Must |
| FR-LEAVE-002 | Managers shall approve or reject leave requests for direct reports. | Must |
| FR-LEAVE-003 | HR Admins shall view and override leave requests when authorized. | Must |
| FR-LEAVE-004 | The system shall calculate and display leave balances. | Should |
| FR-LEAVE-005 | The system shall show team leave calendar visibility to managers. | Should |

### Employee Documents

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-DOC-001 | HR Admins shall upload employee documents. | Must |
| FR-DOC-002 | Employees shall view documents explicitly assigned to them and allowed for employee access. | Must |
| FR-DOC-003 | The system shall classify documents by category and sensitivity. | Must |
| FR-DOC-004 | The system shall prevent public file access. | Must |
| FR-DOC-005 | The system shall track document upload, view, download, replacement, and deletion actions. | Must |

### Candidate Category Management

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-CAT-001 | HR Admins shall create, update, archive, and view candidate CV categories. | Must |
| FR-CAT-002 | Categories shall have a name, description, status, owner, and optional parent category. | Must |
| FR-CAT-003 | The system shall support category-level RBAC configuration. | Must |
| FR-CAT-004 | The system shall allow authorized users to move a candidate CV between categories. | Should |
| FR-CAT-005 | The system shall record category changes in the audit log. | Must |

### CV Upload And Candidate Records

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-CV-001 | Authorized users shall upload CV files into a selected candidate category. | Must |
| FR-CV-002 | The system shall support PDF and DOCX upload in MVP. | Must |
| FR-CV-003 | The system shall validate file type, file size, and malware scan result before parsing. | Must |
| FR-CV-004 | The system shall preserve the original uploaded CV file. | Must |
| FR-CV-005 | The system shall create or link a candidate record for each uploaded CV. | Must |
| FR-CV-006 | The system shall detect likely duplicates by email, phone, and optional normalized name. | Should |
| FR-CV-007 | The system shall support parsing statuses: uploaded, queued, processing, parsed, failed, needs_review. | Must |

### Python CV Extraction Service

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-PARSE-001 | The backend shall enqueue a parsing job after a CV passes validation. | Must |
| FR-PARSE-002 | The Python parser service shall extract text from PDF and DOCX files. | Must |
| FR-PARSE-003 | The parser shall extract candidate name, email, phone, skills, education, experience, current title, links, and confidence score where available. | Must |
| FR-PARSE-004 | The parser shall return structured extraction results to the backend. | Must |
| FR-PARSE-005 | The backend shall allow authorized users to review and correct extracted data. | Must |
| FR-PARSE-006 | Parser failures shall be visible to authorized HR users and retryable. | Should |

### Candidate Search And Review

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-SEARCH-001 | Authorized users shall search candidates by name, skills, title, category, and parsing status. | Must |
| FR-SEARCH-002 | Users shall only see candidates in categories where they have permission. | Must |
| FR-SEARCH-003 | Authorized users shall shortlist candidates. | Should |
| FR-SEARCH-004 | Assigned interviewers shall add feedback to candidates assigned to them. | Should |

## Non-Functional Requirements

| ID | Requirement |
| --- | --- |
| NFR-SEC-001 | All sensitive HR and candidate data access must be authorization checked on the server side. |
| NFR-SEC-002 | Files must be stored outside public web roots and served only through authorized backend endpoints or signed short-lived access. |
| NFR-SEC-003 | Audit logs must be append-only from application behavior. |
| NFR-PRIV-001 | Candidate and employee personal data must support retention and deletion workflows. |
| NFR-REL-001 | CV parsing must be asynchronous so uploads do not depend on parser completion. |
| NFR-OBS-001 | The system must expose operational status for upload, queue, parser, and extraction failures. |
| NFR-PERF-001 | Basic candidate and employee searches should return within 2 seconds for typical MVP data volumes. |
| NFR-MAINT-001 | Modules should be separated by domain boundaries to allow future service extraction if needed. |

## Business Rules

| ID | Rule |
| --- | --- |
| BR-001 | Users cannot access candidate CVs unless role permission and category permission both allow the action. |
| BR-002 | System Admin technical access does not imply business access to view sensitive CV or employee document content. |
| BR-003 | Original CV files cannot be modified after upload; replacements create new file versions. |
| BR-004 | Parsed CV data is not trusted as final until reviewed or accepted by an authorized user. |
| BR-005 | Moving a CV to another category requires permission on both source and target categories. |
| BR-006 | Deleted candidate records must follow retention and audit policy; hard deletion requires elevated approval. |

## Traceability

| Business Goal | Requirement Coverage |
| --- | --- |
| BG-001 | FR-EMP, FR-LEAVE, FR-DOC |
| BG-002 | FR-EMP, FR-LEAVE, FR-DOC |
| BG-003 | FR-LEAVE, approval-related business rules |
| BG-004 | FR-AUTH, NFR-SEC, NFR-PRIV, BR-001 to BR-006 |
| BG-005 | FR-CAT, FR-CV, FR-PARSE, FR-SEARCH |
| BG-006 | NFR-MAINT, parser service architecture, integration-ready design |

