# RBAC Matrix

## Permission Model

Access is evaluated using both global role permissions and resource-scoped permissions.

For candidate CV access:

```text
allow = global_role_allows_action
    AND category_permission_allows_action
    AND record_assignment_or_scope_allows_action
```

The backend must enforce this rule for every candidate and CV endpoint.

## Roles

| Role | Description |
| --- | --- |
| Employee | Standard employee self-service user. |
| Manager | People manager with direct-report access. |
| HR Admin | HR operations owner with broad HR access. |
| Recruiter | Recruitment user who manages candidate CVs in assigned categories. |
| Hiring Interviewer | User assigned to specific candidates or interview rounds. |
| System Admin | Technical administrator for configuration and platform operations. |

## Global Permission Matrix

| Capability | Employee | Manager | HR Admin | Recruiter | Hiring Interviewer | System Admin |
| --- | --- | --- | --- | --- | --- | --- |
| View own profile | Allow | Allow | Allow | Allow | Allow | Allow |
| Edit own allowed profile fields | Allow | Allow | Allow | Allow | Allow | Allow |
| View direct reports | Deny | Allow | Allow | Deny | Deny | Deny |
| Manage employee profiles | Deny | Deny | Allow | Deny | Deny | Deny |
| Submit leave request | Allow | Allow | Allow | Allow | Allow | Allow |
| Approve direct-report leave | Deny | Allow | Allow | Deny | Deny | Deny |
| Upload employee documents | Deny | Deny | Allow | Deny | Deny | Deny |
| Manage candidate categories | Deny | Deny | Allow | Deny | Deny | Deny |
| Configure category RBAC | Deny | Deny | Allow | Deny | Deny | Technical only |
| Configure system settings | Deny | Deny | Limited | Deny | Deny | Allow |
| View audit logs | Deny | Deny | Allow | Limited own-scope | Deny | Technical metadata only |

## Candidate CV Actions

| Action | Description |
| --- | --- |
| `CV_UPLOAD` | Upload a CV into a category. |
| `CV_VIEW_PROFILE` | View candidate summary and extracted profile. |
| `CV_VIEW_FILE` | View original CV file. |
| `CV_DOWNLOAD` | Download original CV file. |
| `CV_PARSE` | Trigger or retry parsing. |
| `CV_EDIT_EXTRACTED_DATA` | Correct parsed data. |
| `CV_MOVE_CATEGORY` | Move CV to another category. |
| `CV_DELETE` | Delete or request deletion according to retention policy. |
| `CV_ASSIGN` | Assign candidate to hiring manager or interviewer. |
| `CV_COMMENT` | Add internal comments or feedback. |
| `CV_SHORTLIST` | Mark candidate as shortlisted. |
| `CV_EXPORT` | Export candidate data. |

## Category Permission Matrix Example

| Role / User Scope | Backend Engineering | Finance | Executive Hiring | Internship |
| --- | --- | --- | --- | --- |
| HR Admin | All actions | All actions | All actions | All actions |
| Recruiter - Engineering | Upload, view, parse, edit, shortlist, assign | Deny | Deny | View |
| Recruiter - Finance | Deny | Upload, view, parse, edit, shortlist, assign | Deny | View |
| Hiring Manager - Engineering | View profile, view file, comment, shortlist assigned | Deny | Deny | Deny |
| Hiring Interviewer | View assigned profile, view assigned file, comment | Deny | Deny | Deny |
| System Admin | Technical metadata only | Technical metadata only | Technical metadata only | Technical metadata only |

## Enforcement Rules

| ID | Rule |
| --- | --- |
| RBAC-001 | Category permissions must be evaluated on every candidate list, detail, file, parse, edit, move, delete, assign, comment, and export action. |
| RBAC-002 | Users with no category permission must not see category names, candidate counts, or candidate metadata for that category unless explicitly allowed. |
| RBAC-003 | Assignment-based access is narrower than category access and should not grant category-wide browsing. |
| RBAC-004 | System Admin access is limited to operational metadata unless a business role is explicitly granted. |
| RBAC-005 | Moving CVs requires source category `CV_MOVE_CATEGORY` and target category `CV_UPLOAD` or equivalent import permission. |
| RBAC-006 | Export and download permissions must be separate from view permissions. |
| RBAC-007 | Permission changes must invalidate cached authorization decisions quickly. |

