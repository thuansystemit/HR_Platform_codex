# HR Platform Backend

Spring Boot backend for the HR Platform MVP.

## Stack

- Java 21
- Spring Boot
- PostgreSQL
- Flyway
- Redis Streams
- Local filesystem storage

## Module Layout

| Package | Responsibility |
| --- | --- |
| `com.hrportal.platform` | Cross-cutting platform concerns: configuration, errors, health, audit foundation. |
| `com.hrportal.iam` | Identity, users, roles, permissions, authentication, and authorization. |
| `com.hrportal.employee` | Employee profiles, departments, positions, manager relationships. |
| `com.hrportal.leave` | Leave type, balance, request, and approval workflows. |
| `com.hrportal.document` | Employee document metadata and local file storage integration. |
| `com.hrportal.recruitment` | Candidate categories, category RBAC, CV records, candidate profile review. |
| `com.hrportal.parser` | Parser job orchestration, Redis Stream integration, parser callbacks. |

## Local Verification

Use the Java and Maven paths required by the AI Agentic SDLC Java rule:

```bash
export JAVA_HOME=/opt/tools/jdk-21.0.11/Contents/Home
export MAVEN_HOME=/opt/tools/apache-maven-3.9.16
export PATH=$MAVEN_HOME/bin:$JAVA_HOME/bin:$PATH
mvn clean install
```

