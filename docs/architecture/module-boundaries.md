# Mealth — Module Boundaries

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Domain Modules (17 Core Modules)

| # | Module | Responsibilities | Data Ownership | Key Dependencies | Failure Handling |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | **Identity & Auth** | Login, OTP/OAuth, JWT issuance, refresh rotation, device/session revocation | `users`, `sessions`, `devices` | Redis (revocation/rate limit) | Fail-closed; revoke token family on reuse |
| 2 | **Family & Membership** | Family creation, member invites, patient profiles | `families`, `family_members`, `patient_profiles`, `invitations` | Identity | Reject cross-family operations |
| 3 | **Consent & Permissions** | Role & granular patient-level access checks | `consents` | Family | Default deny; audit all denials |
| 4 | **Medical Vault** | Upload, quarantine, pre-signed/streamed access, versioning | `documents`, `document_versions`, `document_pages` | S3, Consent | Quarantine on scan failure |
| 5 | **Document Intelligence** | Async OCR, classification, structured extraction | `processing_jobs`, `document_extractions` | Vault, OCR/LLM providers | Exponential backoff, `NEEDS_REVIEW`, DLQ |
| 6 | **Medical Memory (RAG)** | Hybrid SQL + FTS + pgvector retrieval, grounded synthesis | `document_chunks`, `embeddings` | Consent, Obs, Vault, LLM | Abstain if evidence missing |
| 7 | **Medical Observations** | Normalised lab results, units, reference ranges, verification status | `medical_observations` | Document Intelligence, Consent | Preserve raw values; flag unit mismatch |
| 8 | **Prescriptions & Meds** | Prescriptions, medication schedules, reminders | `prescriptions`, `medications`, `medication_schedules` | Consent, Notifications | Never auto-alter dosage |
| 9 | **Medication Inventory** | Pill counts, refill alerts | `inventory_events` | Prescriptions | User-confirmed updates only |
| 10 | **Appointments** | Doctor visits, pre-visit prep | `appointments` | Family, Notifications | Idempotent reminders |
| 11 | **Voice Assistant** | Speech-to-text, intent routing, TTS | `voice_sessions` | RAG, Speech provider | Fallback to text on STT failure |
| 12 | **CareCall** | Consent-based outbound/inbound care calls | `call_events` | Consent, Voice | Explicit consent check before call |
| 13 | **Notifications** | Push (FCM/APNs), in-app alerts | `notification_logs` | Redis/Workers | Retry with backoff; no PHI in push body |
| 14 | **Pharmacy Integrations** | Future partner order handoff (M9) | `pharmacy_orders` | Prescriptions, Consent | Explicit user approval required |
| 15 | **Health Insights** | Longitudinal biomarker trends linked to evidence | Read-only over `medical_observations` | Observations, Consent | No diagnostic claims |
| 16 | **Secure Sharing** | Time-bound, revocable external share links | `sharing_links` | Vault, Consent, Audit | Immediate server-side revocation |
| 17 | **Audit & Compliance** | Immutable access & mutation logs | `audit_logs` | All modules | Append-only; async/outbox if needed |

---

## 2. Dependency Rules

1. Modules communicate via **explicit Python service interfaces** or **domain events (transactional outbox)**—never by reaching into another module's private SQLAlchemy models.
2. **Consent & Permissions** is a cross-cutting gatekeeper: every patient-scoped read/write must pass through it.
