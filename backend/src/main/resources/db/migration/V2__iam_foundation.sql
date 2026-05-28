CREATE TABLE app_users (
    id UUID PRIMARY KEY,
    username VARCHAR(80) NOT NULL UNIQUE,
    email VARCHAR(180) NOT NULL UNIQUE,
    display_name VARCHAR(180) NOT NULL,
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE roles (
    id UUID PRIMARY KEY,
    code VARCHAR(80) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    description VARCHAR(500)
);

CREATE TABLE permissions (
    id UUID PRIMARY KEY,
    code VARCHAR(120) NOT NULL UNIQUE,
    description VARCHAR(500) NOT NULL
);

CREATE TABLE user_roles (
    user_id UUID NOT NULL REFERENCES app_users(id),
    role_id UUID NOT NULL REFERENCES roles(id),
    PRIMARY KEY (user_id, role_id)
);

CREATE TABLE role_permissions (
    role_id UUID NOT NULL REFERENCES roles(id),
    permission_id UUID NOT NULL REFERENCES permissions(id),
    PRIMARY KEY (role_id, permission_id)
);

CREATE INDEX idx_user_roles_user_id ON user_roles(user_id);
CREATE INDEX idx_role_permissions_role_id ON role_permissions(role_id);

INSERT INTO roles (id, code, name, description) VALUES
('10000000-0000-0000-0000-000000000001', 'EMPLOYEE', 'Employee', 'Standard employee self-service user.'),
('10000000-0000-0000-0000-000000000002', 'MANAGER', 'Manager', 'People manager with direct-report access.'),
('10000000-0000-0000-0000-000000000003', 'HR_ADMIN', 'HR Admin', 'HR operations owner with broad HR access.'),
('10000000-0000-0000-0000-000000000004', 'RECRUITER', 'Recruiter', 'Recruitment user who manages candidate CVs in assigned categories.'),
('10000000-0000-0000-0000-000000000005', 'HIRING_INTERVIEWER', 'Hiring Interviewer', 'User assigned to specific candidates or interview rounds.'),
('10000000-0000-0000-0000-000000000006', 'SYSTEM_ADMIN', 'System Admin', 'Technical administrator for configuration and platform operations.');

INSERT INTO permissions (id, code, description) VALUES
('20000000-0000-0000-0000-000000000001', 'PROFILE_VIEW_OWN', 'View own profile.'),
('20000000-0000-0000-0000-000000000002', 'PROFILE_EDIT_OWN', 'Edit own allowed profile fields.'),
('20000000-0000-0000-0000-000000000003', 'EMPLOYEE_VIEW_DIRECT_REPORTS', 'View direct-report employee profiles.'),
('20000000-0000-0000-0000-000000000004', 'EMPLOYEE_MANAGE', 'Manage employee profiles.'),
('20000000-0000-0000-0000-000000000005', 'LEAVE_SUBMIT', 'Submit leave requests.'),
('20000000-0000-0000-0000-000000000006', 'LEAVE_APPROVE_DIRECT_REPORTS', 'Approve direct-report leave requests.'),
('20000000-0000-0000-0000-000000000007', 'DOCUMENT_UPLOAD_EMPLOYEE', 'Upload employee documents.'),
('20000000-0000-0000-0000-000000000008', 'CANDIDATE_CATEGORY_MANAGE', 'Manage candidate categories.'),
('20000000-0000-0000-0000-000000000009', 'CATEGORY_RBAC_CONFIGURE', 'Configure candidate category RBAC.'),
('20000000-0000-0000-0000-000000000010', 'SYSTEM_SETTINGS_CONFIGURE', 'Configure system settings.'),
('20000000-0000-0000-0000-000000000011', 'AUDIT_VIEW', 'View audit logs.'),
('20000000-0000-0000-0000-000000000012', 'CV_UPLOAD', 'Upload a CV into a category.'),
('20000000-0000-0000-0000-000000000013', 'CV_VIEW_PROFILE', 'View candidate summary and extracted profile.'),
('20000000-0000-0000-0000-000000000014', 'CV_VIEW_FILE', 'View original CV file.'),
('20000000-0000-0000-0000-000000000015', 'CV_DOWNLOAD', 'Download original CV file.'),
('20000000-0000-0000-0000-000000000016', 'CV_PARSE', 'Trigger or retry parsing.'),
('20000000-0000-0000-0000-000000000017', 'CV_EDIT_EXTRACTED_DATA', 'Correct parsed CV data.'),
('20000000-0000-0000-0000-000000000018', 'CV_MOVE_CATEGORY', 'Move CV to another category.'),
('20000000-0000-0000-0000-000000000019', 'CV_DELETE', 'Delete or request deletion for a candidate CV.'),
('20000000-0000-0000-0000-000000000020', 'CV_ASSIGN', 'Assign candidate to hiring manager or interviewer.'),
('20000000-0000-0000-0000-000000000021', 'CV_COMMENT', 'Add internal comments or feedback.'),
('20000000-0000-0000-0000-000000000022', 'CV_SHORTLIST', 'Mark candidate as shortlisted.'),
('20000000-0000-0000-0000-000000000023', 'CV_EXPORT', 'Export candidate data.');

INSERT INTO app_users (id, username, email, display_name, status, created_at, updated_at) VALUES
('30000000-0000-0000-0000-000000000001', 'system.admin', 'system.admin@hr.local', 'System Admin', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('30000000-0000-0000-0000-000000000002', 'hr.admin', 'hr.admin@hr.local', 'HR Admin', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('30000000-0000-0000-0000-000000000003', 'recruiter', 'recruiter@hr.local', 'Recruiter', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO user_roles (user_id, role_id) VALUES
('30000000-0000-0000-0000-000000000001', '10000000-0000-0000-0000-000000000006'),
('30000000-0000-0000-0000-000000000002', '10000000-0000-0000-0000-000000000003'),
('30000000-0000-0000-0000-000000000003', '10000000-0000-0000-0000-000000000004');

INSERT INTO role_permissions (role_id, permission_id)
SELECT '10000000-0000-0000-0000-000000000001', id
FROM permissions
WHERE code IN ('PROFILE_VIEW_OWN', 'PROFILE_EDIT_OWN', 'LEAVE_SUBMIT');

INSERT INTO role_permissions (role_id, permission_id)
SELECT '10000000-0000-0000-0000-000000000002', id
FROM permissions
WHERE code IN ('PROFILE_VIEW_OWN', 'PROFILE_EDIT_OWN', 'EMPLOYEE_VIEW_DIRECT_REPORTS', 'LEAVE_SUBMIT', 'LEAVE_APPROVE_DIRECT_REPORTS');

INSERT INTO role_permissions (role_id, permission_id)
SELECT '10000000-0000-0000-0000-000000000003', id
FROM permissions
WHERE code IN (
    'PROFILE_VIEW_OWN',
    'PROFILE_EDIT_OWN',
    'EMPLOYEE_VIEW_DIRECT_REPORTS',
    'EMPLOYEE_MANAGE',
    'LEAVE_SUBMIT',
    'LEAVE_APPROVE_DIRECT_REPORTS',
    'DOCUMENT_UPLOAD_EMPLOYEE',
    'CANDIDATE_CATEGORY_MANAGE',
    'CATEGORY_RBAC_CONFIGURE',
    'AUDIT_VIEW',
    'CV_UPLOAD',
    'CV_VIEW_PROFILE',
    'CV_VIEW_FILE',
    'CV_DOWNLOAD',
    'CV_PARSE',
    'CV_EDIT_EXTRACTED_DATA',
    'CV_MOVE_CATEGORY',
    'CV_DELETE',
    'CV_ASSIGN',
    'CV_COMMENT',
    'CV_SHORTLIST',
    'CV_EXPORT'
);

INSERT INTO role_permissions (role_id, permission_id)
SELECT '10000000-0000-0000-0000-000000000004', id
FROM permissions
WHERE code IN ('PROFILE_VIEW_OWN', 'PROFILE_EDIT_OWN', 'LEAVE_SUBMIT', 'CV_UPLOAD', 'CV_VIEW_PROFILE', 'CV_VIEW_FILE', 'CV_PARSE', 'CV_EDIT_EXTRACTED_DATA', 'CV_ASSIGN', 'CV_COMMENT', 'CV_SHORTLIST');

INSERT INTO role_permissions (role_id, permission_id)
SELECT '10000000-0000-0000-0000-000000000005', id
FROM permissions
WHERE code IN ('PROFILE_VIEW_OWN', 'PROFILE_EDIT_OWN', 'LEAVE_SUBMIT', 'CV_VIEW_PROFILE', 'CV_VIEW_FILE', 'CV_COMMENT');

INSERT INTO role_permissions (role_id, permission_id)
SELECT '10000000-0000-0000-0000-000000000006', id
FROM permissions
WHERE code IN ('PROFILE_VIEW_OWN', 'PROFILE_EDIT_OWN', 'LEAVE_SUBMIT', 'SYSTEM_SETTINGS_CONFIGURE');
