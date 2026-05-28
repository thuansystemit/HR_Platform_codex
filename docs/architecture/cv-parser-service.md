# Python CV Parser Service

## Purpose

The Python CV Parser Service extracts structured candidate information from uploaded CV files. It is a supporting service for the HR backend and does not own candidate business rules or authorization.

## Responsibilities

- Consume parser jobs from the queue.
- Retrieve only the file required for the assigned parser job.
- Extract text from PDF and DOCX files.
- Extract structured candidate fields.
- Return parser result, confidence score, and errors to the HR backend.
- Avoid storing original CV files permanently.

## Non-Responsibilities

- User authentication for HR users.
- Category RBAC decisions.
- Candidate lifecycle state management.
- Final hiring recommendations.
- Long-term storage of original CV files.

## Parser Input

| Field | Description |
| --- | --- |
| job_id | Parser job identifier. |
| candidate_cv_id | Candidate CV identifier. |
| file_access_ref | Short-lived file reference or backend retrieval endpoint. |
| filename | Original filename. |
| content_type | File MIME type. |
| schema_version | Expected result schema version. |

## Parser Output

| Field | Description |
| --- | --- |
| job_id | Parser job identifier. |
| status | `parsed`, `failed`, or `needs_review`. |
| raw_text_ref | Optional reference to extracted text if stored by backend policy. |
| candidate_name | Extracted candidate name. |
| emails | Extracted email addresses. |
| phones | Extracted phone numbers. |
| location | Extracted location. |
| current_title | Extracted current title. |
| current_company | Extracted current company. |
| years_experience | Estimated years of experience. |
| skills | Extracted skills with confidence where possible. |
| education | Extracted education records. |
| experience | Extracted employment history. |
| links | LinkedIn, GitHub, portfolio, or other links. |
| confidence_score | Overall parser confidence. |
| errors | Error code and message when parsing fails. |

## Processing Flow

1. Receive parser job.
2. Mark job as processing through backend API or queue acknowledgement model.
3. Retrieve file using job-scoped access.
4. Extract raw text.
5. Extract structured fields.
6. Validate output schema.
7. Submit parser result to backend.
8. Delete temporary local files.

## MVP Technology Options

| Need | Candidate Library |
| --- | --- |
| PDF text extraction | `pypdf`, `pdfplumber` |
| DOCX text extraction | `python-docx` |
| Data validation | `pydantic` |
| API service | `FastAPI` |
| Queue worker | Celery, RQ, or native queue consumer |
| NLP enhancement | spaCy later, not required for first parser |

## Security Controls

- Parser receives only job-scoped file access.
- Parser must not log full CV text or sensitive personal data.
- Temporary files must be deleted after processing.
- Parser callback to backend must be authenticated.
- Parser service must reject unsupported file types.
- Parser must run with least-privilege storage and network access.

## Failure Handling

| Failure | Expected Behavior |
| --- | --- |
| Unsupported file type | Mark job failed with `UNSUPPORTED_FILE_TYPE`. |
| File retrieval failure | Retry if transient; fail after configured attempts. |
| Extraction failure | Mark job failed and preserve original CV for manual review. |
| Low confidence | Mark result `needs_review`. |
| Backend callback failure | Retry with idempotency key. |

