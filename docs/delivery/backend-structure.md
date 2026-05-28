# Backend Structure

## Purpose

Define the first backend structure for the HR Platform MVP before feature implementation begins.

## Backend Location

Backend source code is located under:

```text
backend/
```

## Technology Baseline

| Concern | Choice |
| --- | --- |
| Runtime | Java 21 |
| Framework | Spring Boot |
| Build | Maven |
| Database | PostgreSQL |
| Migration | Flyway |
| Queue | Redis Streams |
| File Storage | Local filesystem storage |
| Security | Spring Security |
| Tests | JUnit and Spring Boot Test |

## Package Structure

```text
com.hrportal
  platform
    audit
    config
    exception
    health
  iam
  employee
  leave
  document
  recruitment
  parser
```

## Package Responsibilities

| Package | Responsibility |
| --- | --- |
| `platform.audit` | Shared audit foundation for sensitive user actions. |
| `platform.config` | Application configuration, security shell, storage and Redis properties. |
| `platform.exception` | Consistent API error responses and validation error handling. |
| `platform.health` | Lightweight backend health endpoint. |
| `iam` | Identity, users, roles, permissions, authentication, authorization. |
| `employee` | Employee profiles, departments, positions, and manager relationships. |
| `leave` | Leave requests, balances, approval decisions, and calendars. |
| `document` | Employee documents and local file storage integration. |
| `recruitment` | Candidate categories, category RBAC, CV records, candidate review. |
| `parser` | Redis Stream parser jobs, parser callbacks, retries, and failed-job handling. |

## Current Scaffold Scope

Included:
- Maven Spring Boot backend project.
- Java 21 configuration.
- Baseline package layout.
- Spring Security shell.
- Configuration properties for local file storage and Redis Streams.
- Global error response structure.
- Health endpoint.
- Flyway baseline migration for audit events.
- Basic test skeleton.

Not yet included:
- User, role, and permission entities.
- Authentication implementation.
- Category RBAC evaluator.
- Employee domain tables.
- Document upload and storage service.
- Redis Stream producer/consumer implementation.
- Parser callback API.

## First Implementation Slice

Recommended first backend slice:

1. IAM database schema for users, roles, permissions, and role assignments.
2. Audit event service.
3. Permission evaluator interface.
4. Authentication strategy decision for local login versus SSO-ready shell.
5. Tests for permission evaluation and audit creation.

## Definition Of Ready Check

Backend implementation should proceed only when:
- M1 Foundation scope is confirmed.
- Authentication MVP behavior is confirmed.
- PostgreSQL local database settings are confirmed.
- Redis local settings are confirmed.
- Local storage root is confirmed.
- Security requirements for authentication and audit are reviewed.

## Build Command

```bash
export JAVA_HOME=/opt/tools/jdk-21.0.11/Contents/Home
export MAVEN_HOME=/opt/tools/apache-maven-3.9.16
export PATH=$MAVEN_HOME/bin:$JAVA_HOME/bin:$PATH
cd backend
mvn clean install
```

