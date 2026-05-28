# GitHub CI/CD

## Purpose

Define the initial GitHub Actions workflow for the HR Platform repository.

## Workflow

| Workflow | File | Trigger | Purpose |
| --- | --- | --- | --- |
| Backend CI | `.github/workflows/backend-ci.yml` | Push and pull request to `master` | Build and test the Spring Boot backend. |

## Backend CI Steps

1. Checkout repository.
2. Set up Java 21 using Temurin.
3. Cache Maven dependencies.
4. Run `mvn --batch-mode clean verify` inside `backend`.
5. Upload Surefire test reports as an artifact.

## Local Evidence Before Push

The backend was verified locally with the AI Agentic SDLC Java toolchain:

```bash
export JAVA_HOME=/opt/tools/jdk-21.0.11/Contents/Home
export MAVEN_HOME=/opt/tools/apache-maven-3.9.16
export PATH=$MAVEN_HOME/bin:$JAVA_HOME/bin:$PATH
cd backend
mvn clean install
```

Result:

```text
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Security Considerations

- No secrets are required by the initial workflow.
- Workflow permissions are read-only for repository contents.
- Test reports are uploaded for auditability.
- The workflow does not deploy or publish artifacts.

## Deployment Notes

No deployment is configured yet. This workflow only validates the backend build.

## Rollback

Rollback is a normal Git revert of the workflow commit if the CI setup is incorrect.

