# Security And Privacy Requirements

## Security Objectives

- Prevent unauthorized access to employee and candidate personal data.
- Enforce category-level RBAC for candidate CVs.
- Preserve auditability for sensitive operations.
- Protect uploaded documents and CV files.
- Support privacy retention and deletion workflows.

## Sensitive Data

| Data Type | Sensitivity |
| --- | --- |
| Employee personal profile | High |
| Employee documents | High |
| Candidate CV files | High |
| Parsed candidate contact details | High |
| Leave requests | Medium to High |
| Interview notes | Medium to High |
| Audit logs | High |

## Required Controls

| ID | Control |
| --- | --- |
| SEC-001 | Enforce server-side authorization for every protected endpoint. |
| SEC-002 | Enforce category-level permissions for all candidate CV actions. |
| SEC-003 | Separate view, download, export, edit, delete, and permission-management actions. |
| SEC-004 | Store files outside public access paths. |
| SEC-005 | Use backend file streaming after authorization checks for local file storage. |
| SEC-006 | Scan uploaded files for malware before parser processing or user download. |
| SEC-007 | Validate file type, file extension, MIME type, and size. |
| SEC-008 | Do not log full CV text, employee document content, or secrets. |
| SEC-009 | Record audit events for upload, view, download, parse, edit, move, delete, export, and permission changes. |
| SEC-010 | Protect parser callbacks with service authentication and idempotency. |
| SEC-011 | Encrypt sensitive data at rest where supported by infrastructure. |
| SEC-012 | Use transport encryption for all user and service traffic. |

## Privacy Requirements

| ID | Requirement |
| --- | --- |
| PRIV-001 | Candidate records must support retention status and deletion workflow. |
| PRIV-002 | Rejected or inactive candidates should be removable or anonymizable based on policy. |
| PRIV-003 | Users should only see candidate data required for their hiring role. |
| PRIV-004 | Export actions must be restricted and audited. |
| PRIV-005 | The system should record candidate source and consent status if required by target jurisdiction. |

## Threat Scenarios

| ID | Scenario | Mitigation |
| --- | --- | --- |
| TH-001 | Recruiter accesses executive candidate category without approval. | Category RBAC, hidden unauthorized categories, audit logs. |
| TH-002 | User guesses CV file URL. | No public URLs; signed short-lived access after authorization. |
| TH-003 | Malicious file uploaded as CV. | File validation, malware scanning, parser sandboxing. |
| TH-004 | Parser logs sensitive CV text. | Logging policy, redaction, tests for logging behavior. |
| TH-005 | System Admin views sensitive CVs through technical access. | Separate technical metadata access from business content access. |
| TH-006 | Authorization result cached after permission removal. | Short cache TTL and permission-change invalidation. |

## Security Review Gate

Before production release, the Security Agent must confirm:
- RBAC tests cover positive and negative cases.
- Category permission checks exist for list, detail, file, download, parser, edit, move, delete, comment, assign, and export.
- Upload validation and malware scanning are implemented or formally risk accepted.
- Secrets are not committed.
- Parser service uses least-privilege file access.
- Audit events are generated for sensitive actions.
