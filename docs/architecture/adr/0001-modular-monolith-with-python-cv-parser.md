# ADR-0001: Modular Monolith With Python CV Parser Service

## Status

Proposed

## Context

The HR Platform must support employee operations, leave, documents, candidate CV category management, category-scoped RBAC, and CV parsing. Most business behavior shares identity, authorization, audit, and workflow concerns. CV parsing, however, benefits from Python libraries and may have different scaling and dependency characteristics.

## Decision

Use a modular backend application for the core HR Platform and a separate Python CV Parser Service for asynchronous CV extraction.

The backend owns:
- User identity integration.
- RBAC and category-scoped authorization.
- Employee, leave, document, candidate, and audit records.
- File metadata and parser job orchestration.

The Python parser owns:
- CV text extraction.
- Structured extraction.
- Parser confidence and failure reporting.

## Consequences

Positive:
- Faster MVP delivery than a full microservice architecture.
- Authorization and audit remain centralized.
- Parser can use Python-native tooling without forcing Python into the entire platform.
- Future service extraction remains possible through clear module boundaries.

Negative:
- Backend module boundaries require discipline.
- Queue and parser operations add deployment complexity.
- Parser results require human review because extraction is probabilistic.

## Alternatives Considered

| Alternative | Reason Not Selected |
| --- | --- |
| Full microservices from start | Too much operational overhead for MVP. |
| Single backend including parser | CV parsing dependencies and runtime needs are better isolated in Python. |
| Manual CV entry only | Does not meet recruitment efficiency goal. |

