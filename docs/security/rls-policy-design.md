# Mealth — PostgreSQL Row-Level Security (RLS) Policy Design

**Document Status:** M0.1 Adversarial Review  
**Last Updated:** 2026-12-30  

---

## 1. Role Separation & Bypass Prevention

- **`mealth_migrator` (Owner Role):** Owns tables and runs Alembic migrations. Never used by the FastAPI runtime.
- **`mealth_app` (Runtime Role):** `NOSUPERUSER NOCREATEDB NOCREATEROLE NOBYPASSRLS`.
- **`FORCE ROW LEVEL SECURITY`:** Enabled on all scoped tables so even table-owner queries cannot accidentally bypass RLS if misconfigured.

---

## 2. Transaction-Scoped Context & Default Deny

Every API request and worker task executes inside an explicit transaction:
```sql
BEGIN;
SET LOCAL app.current_family_id = '<uuid>';
SET LOCAL app.current_user_id   = '<uuid>';
-- Queries execute here; missing/empty GUC evaluates to NULL -> DENY ALL
COMMIT;
```
> **Threat Limitation:** Application-settable GUCs are **defense-in-depth**, not a substitute for SQL-injection protection or server-side consent checks.

---

## 3. Policy Pseudocode & Table Coverage Matrix

```sql
ALTER TABLE documents ENABLE ROW LEVEL SECURITY;
ALTER TABLE documents FORCE ROW LEVEL SECURITY;

CREATE POLICY documents_family_isolation ON documents
  USING (
    family_id = NULLIF(current_setting('app.current_family_id', true), '')::uuid
  )
  WITH CHECK (
    family_id = NULLIF(current_setting('app.current_family_id', true), '')::uuid
  );
```

**Scoped Tables (All require `FORCE ROW LEVEL SECURITY`):**
`documents`, `document_versions`, `document_pages`, `processing_jobs`, `document_extractions`, `medical_observations`, `prescriptions`, `medications`, `medication_schedules`, `inventory_events`, `appointments`, `document_chunks`, `embeddings`, `sharing_links`.

**Negative Tests Required in M2:**
1. Runtime role with missing `app.current_family_id` → returns 0 rows / denies insert.
2. Runtime role querying forged `family_id` / `patient_id` / `document_id` → 0 rows.
3. Vector search (`pgvector`) across families → 0 cross-family chunks returned.
4. Worker task establishes context from DB-verified `processing_jobs.family_id`, never trusting raw queue payload.
