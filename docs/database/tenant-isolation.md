# Mealth — Tenant & Family Isolation

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Isolation Strategy (Defense in Depth)

1. **Application-Layer Authorisation (Primary):** Every repository query and service method requires `actor_user_id`, `family_id`, and `patient_id`, verified against `consents` before any SQL execution.
2. **PostgreSQL Row-Level Security (RLS) (Secondary Defense — see [rls-policy-design.md](../security/rls-policy-design.md)):**
   - **Role Separation:** `mealth_migrator` (table owner, migrations only) vs. `mealth_app` (runtime role: `NOSUPERUSER NOBYPASSRLS`).
   - Enable `FORCE ROW LEVEL SECURITY` on all family/patient-scoped tables (`patient_profiles`, `documents`, `document_versions`, `document_pages`, `processing_jobs`, `document_extractions`, `medical_observations`, `prescriptions`, `medications`, `medication_schedules`, `inventory_events`, `appointments`, `document_chunks`, `embeddings`, `consents`, `sharing_links`).
   - **Connection Pooling Safety:** Execute `SET LOCAL app.current_family_id = :fid` and `SET LOCAL app.current_user_id = :uid` **inside an explicit database transaction**; missing/empty context denies all rows by default.
   - **Threat Limitation:** Custom PostgreSQL session variables (GUCs) are **not** cryptographic identity; SQL injection protection and application-layer authorisation remain essential.

---

## 2. Family Isolation Diagram

```mermaid
flowchart LR
    Req["API Request + JWT"] --> Auth["Verify JWT -> user_id"]
    Auth --> Consent["Check family_members + consents"]
    Consent -->|Denied| AuditDeny["403 + Audit Log"]
    Consent -->|Allowed| Tx["Begin DB Transaction"]
    Tx --> RLS["SET LOCAL app.current_family_id"]
    RLS --> Query["Execute Scoped Query"]
    Query --> Commit["Commit / Reset Pool Context"]
```
