# Initial Data Model

## Identity And RBAC

| Entity | Key Fields |
| --- | --- |
| User | id, username, email, status, employee_id, created_at, updated_at |
| Role | id, code, name, description |
| UserRole | user_id, role_id |
| Permission | id, code, description |
| RolePermission | role_id, permission_id |
| CandidateCategoryPermission | id, category_id, subject_type, subject_id, action, effect |

`subject_type` should support role-based and user-specific grants, for example `ROLE` and `USER`.

## Employee Domain

| Entity | Key Fields |
| --- | --- |
| EmployeeProfile | id, employee_code, user_id, full_name, email, phone, department_id, position_id, manager_id, location, employment_status, start_date |
| Department | id, code, name, parent_department_id, status |
| Position | id, code, title, level, status |
| LeaveType | id, code, name, paid, requires_reason, status |
| LeaveBalance | id, employee_id, leave_type_id, period, allocated, used, remaining |
| LeaveRequest | id, employee_id, leave_type_id, start_date, end_date, duration, reason, status, submitted_at |
| ApprovalDecision | id, request_type, request_id, approver_id, decision, comment, decided_at |

## Document Domain

| Entity | Key Fields |
| --- | --- |
| DocumentCategory | id, code, name, sensitivity, retention_rule |
| Document | id, owner_type, owner_id, category_id, title, current_version_id, status |
| DocumentVersion | id, document_id, storage_key, filename, content_type, size_bytes, checksum, uploaded_by, uploaded_at |

## Recruitment Domain

| Entity | Key Fields |
| --- | --- |
| CandidateCategory | id, name, description, parent_category_id, owner_user_id, status, created_at |
| Candidate | id, full_name, primary_email, primary_phone, location, current_title, current_company, source, status, created_at |
| CandidateCV | id, candidate_id, category_id, document_version_id, upload_status, parse_status, uploaded_by, uploaded_at |
| CandidateExtractedProfile | id, candidate_cv_id, raw_text_ref, summary, years_experience, confidence_score, reviewed_by, reviewed_at |
| CandidateSkill | id, candidate_id, skill_name, source, confidence_score |
| CandidateExperience | id, candidate_id, company, title, start_date, end_date, description, source |
| CandidateEducation | id, candidate_id, institution, degree, field, start_date, end_date, source |
| CandidateLink | id, candidate_id, link_type, url |
| CandidateAssignment | id, candidate_id, assigned_to_user_id, assignment_type, status, assigned_by, assigned_at |
| CandidateNote | id, candidate_id, author_user_id, note_type, content, visibility, created_at |

## CV Parsing Domain

| Entity | Key Fields |
| --- | --- |
| ParserJob | id, candidate_cv_id, status, attempt_count, queued_at, started_at, completed_at, error_code, error_message |
| ParserResult | id, parser_job_id, schema_version, result_json, confidence_score, created_at |

## Audit Domain

| Entity | Key Fields |
| --- | --- |
| AuditEvent | id, actor_user_id, action, resource_type, resource_id, before_ref, after_ref, ip_address, user_agent, created_at |

## Data Rules

- Sensitive document and CV file content belongs in local file storage for MVP, not directly in the relational database.
- Database records should store server-generated storage paths/keys, checksums, content types, and access metadata.
- Audit records should not store full sensitive document content.
- Candidate extracted data should preserve parser source and confidence so users can distinguish machine extraction from reviewed data.
- Soft deletion should be used for candidate and employee business records unless retention policy permits hard deletion.
