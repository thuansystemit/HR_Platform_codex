# HR Platform Product Brief

## Product Vision

Build an enterprise HR Platform that centralizes employee lifecycle management and recruitment candidate CV management. The platform should provide secure self-service for employees, operational control for HR teams, approval visibility for managers, and structured candidate intelligence for recruiters and hiring teams.

## Business Goals

| ID | Goal | Success Metric |
| --- | --- | --- |
| BG-001 | Reduce manual HR operations and spreadsheet dependency. | 80% of employee profile and leave workflows handled in-platform. |
| BG-002 | Improve employee self-service and request transparency. | Employees can view profile, leave balance, request status, and documents without HR manual response. |
| BG-003 | Standardize HR approval workflows. | Leave and HR data-change requests use traceable approval status. |
| BG-004 | Protect sensitive employee and candidate data. | All access is controlled by role, category, ownership, and audit trail. |
| BG-005 | Improve recruitment data reuse and searchability. | Uploaded CVs are categorized, parsed, searchable, and traceable to source files. |
| BG-006 | Prepare for enterprise integrations. | Architecture supports SSO, payroll, email/calendar, local file storage now, and future ATS integrations. |

## Target Users

| User Group | Primary Needs |
| --- | --- |
| Employee | View and maintain allowed profile fields, submit leave, access documents, track request status. |
| Manager | Review team information, approve leave, review assigned candidate CVs, provide hiring feedback. |
| HR Admin | Maintain employee records, manage documents, configure policies, audit activity, operate recruitment data. |
| Recruiter | Upload CVs, categorize candidates, review parsed profiles, shortlist and assign candidates. |
| Hiring Interviewer | View assigned candidate profiles and CVs, add interview notes where permitted. |
| System Admin | Manage technical settings, users, roles, integrations, and platform health without unnecessary access to sensitive business data. |

## MVP Scope

| Module | Included In MVP |
| --- | --- |
| Authentication and RBAC | Yes |
| Employee Directory | Yes |
| Leave Management | Yes |
| Employee Document Management | Yes |
| Approval Workflow | Yes |
| HR Dashboard | Yes |
| Candidate Category Management | Yes |
| CV Upload and Storage | Yes |
| Category-level RBAC Matrix | Yes |
| Python CV Extraction Service | Yes |
| Candidate Search | Basic database search in MVP |
| Audit Trail | Yes |

## Out Of Scope For MVP

- Payroll processing inside the platform.
- Full applicant tracking system with job posting and external application portal.
- Attendance hardware integration.
- Performance review cycles.
- Compensation planning.
- AI ranking decisions without human review.

## Product Decisions

| ID | Decision |
| --- | --- |
| PD-001 | Candidate CV management is a recruitment module separate from employee management. |
| PD-002 | Category-level RBAC is required for candidate CV access. |
| PD-003 | Original CV files must be preserved unchanged for audit and reprocessing. |
| PD-004 | CV extraction should run asynchronously through a Python parser service. |
| PD-005 | The HR backend owns authorization decisions; the Python parser service does not own business permissions. |

## Assumptions

| ID | Assumption | Validation Owner |
| --- | --- | --- |
| AS-001 | The first release is for a single company, not multi-tenant SaaS. | Product Owner |
| AS-002 | Payroll is integration-ready but not implemented in MVP. | Product Owner |
| AS-003 | The initial parser supports PDF and DOCX files. | Business Analyst |
| AS-004 | CV categories can represent job family, department, hiring pipeline, or talent pool. | Product Owner |
| AS-005 | Candidate data may include personal data and must be treated as sensitive. | Security Agent |

## Open Questions

| ID | Question | Owner |
| --- | --- | --- |
| OQ-001 | Which legal/privacy region is the first compliance target? | Product Owner |
| OQ-002 | Should one candidate be allowed in multiple categories? | Product Owner |
| OQ-003 | Should hiring managers upload CVs or only recruiters and HR admins? | Product Owner |
| OQ-004 | Should interviewers view original CV files or only extracted candidate profiles? | Product Owner |
| OQ-005 | Which identity provider should be supported first, if any? | Solution Architect |
