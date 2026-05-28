# HR Platform User Stories

## Epic: Authentication And RBAC

### US-AUTH-001 Login To Platform

As a platform user, I want to sign in securely so that I can access only the HR functions assigned to me.

Acceptance criteria:
- Given a valid active user, when they sign in, then the system creates an authenticated session.
- Given an inactive user, when they try to sign in, then access is denied.
- Given an authenticated user, when they access a protected function, then the backend checks permission before returning data.

### US-AUTH-002 Manage Category Permissions

As an HR Admin, I want to configure permissions per candidate CV category so that sensitive candidate pools are visible only to approved users.

Acceptance criteria:
- Given a candidate category, HR Admin can assign role and user permissions for allowed actions.
- Given a user without category permission, protected category records are hidden and direct access is denied.
- Given a permission change, the system records who changed it and when.

## Epic: Employee Directory

### US-EMP-001 Maintain Employee Profile

As an HR Admin, I want to maintain employee profiles so that the company has a reliable employee source of truth.

Acceptance criteria:
- HR Admin can create an employee with required identity, employment, department, manager, and status fields.
- HR Admin can update employee profile fields.
- Every profile change is audit logged.

### US-EMP-002 View Own Profile

As an employee, I want to view my own profile so that I can confirm my HR data is correct.

Acceptance criteria:
- Employee can view their own allowed profile fields.
- Employee cannot view another employee's restricted profile unless explicitly authorized.

## Epic: Leave Management

### US-LEAVE-001 Submit Leave Request

As an employee, I want to submit a leave request so that my manager can review my time off.

Acceptance criteria:
- Employee can select leave type, date range, duration, and reason.
- System validates required fields and date range.
- Submitted request is visible to the assigned approver.

### US-LEAVE-002 Approve Leave Request

As a manager, I want to approve or reject leave requests for my team so that team availability is managed.

Acceptance criteria:
- Manager sees pending requests from direct reports.
- Manager can approve or reject with optional comment.
- Employee sees the decision and status update.
- Decision is audit logged.

## Epic: Employee Documents

### US-DOC-001 Upload Employee Document

As an HR Admin, I want to upload employee documents so that employment records are stored securely.

Acceptance criteria:
- HR Admin can upload a document for an employee and assign document category.
- The document is not publicly accessible.
- Upload, view, download, and delete events are audit logged.

## Epic: Candidate Category Management

### US-CAT-001 Create Candidate Category

As an HR Admin, I want to create CV categories so that candidate profiles can be organized by hiring domain.

Acceptance criteria:
- HR Admin can create category name, description, status, owner, and optional parent category.
- Category names must be unique among active sibling categories.
- Archived categories cannot receive new CV uploads unless reactivated.

## Epic: CV Upload And Parsing

### US-CV-001 Upload CV To Category

As a recruiter, I want to upload a CV into a permitted category so that candidate information can be reviewed and parsed.

Acceptance criteria:
- Recruiter can upload PDF or DOCX only into categories where `CV_UPLOAD` is allowed.
- System validates file type and size.
- System stores the original CV and creates a parsing job.
- Upload status changes to `queued` after job creation.

### US-CV-002 Parse CV Asynchronously

As an HR Admin, I want uploaded CVs to be parsed asynchronously so that upload remains fast and parser failures are manageable.

Acceptance criteria:
- Backend creates a parser job after successful upload validation.
- Parser service extracts structured candidate data.
- Backend stores extraction result and parser confidence.
- Parser failures change status to `failed` and expose retry action to authorized users.

### US-CV-003 Review Extracted Candidate Data

As a recruiter, I want to review and correct parsed CV data so that candidate profiles are accurate before use.

Acceptance criteria:
- Authorized recruiter can view original file and extracted data side by side where permitted.
- Recruiter can edit extracted fields.
- System records original extracted value, edited value, editor, and timestamp.

## Epic: Candidate Search

### US-SEARCH-001 Search Candidates By Skill

As a recruiter, I want to search candidates by skill and category so that I can quickly find relevant profiles.

Acceptance criteria:
- Search results include only candidates in categories the user can view.
- Search can filter by category, skill, title, and parsing status.
- Search results show candidate summary, category, source, and last updated date.

