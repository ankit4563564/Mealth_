# Mealth — Canonical Decision Log (Reconciled M0.2)

**Last Updated:** 2026-12-30  
**Authoritative Register:** [canonical-decisions.md](governance/canonical-decisions.md)  

---

| ID | Decision | Status | Notes / Next Verification |
| :--- | :--- | :--- | :--- |
| **D-01** | Modular Monolith (FastAPI) + Async Workers (Celery/Redis) | **Accepted** | Re-evaluate only if worker/API scaling diverges significantly. |
| **D-02** | PostgreSQL 16 + `pgvector` for SQL + FTS + Vector | **Accepted** | Verify HNSW index performance at 100k+ chunks in M5. |
| **D-03** | Provider-independent AI; **no production LLM selected yet**; Gemini **NOT APPROVED** | **Accepted (Reconciled M0.2)** | Complete vendor permitted-use checklist before M4/M5. |
| **D-04** | `LocalFilesystemStorage` (dev) + S3/R2 (prod); **MinIO rejected**; authenticated streaming proxy | **Accepted (Reconciled M0.2)** | Load-test range requests in M3. |
| **D-05** | Non-diagnostic PHR scope; feature-by-feature CDSCO review | **Provisional** | Requires Indian legal/regulatory counsel sign-off before M6/M10. |
| **D-06** | `AndroidKeyStore` + DataStore/Tink (no `EncryptedSharedPreferences`) | **Accepted (M0.2)** | Screen-by-screen `FLAG_SECURE` in M1. |
| **D-07** | `pypdfium2` conditional on dependency/notice audit (**PyMuPDF rejected**) | **Conditional (M0.2)** | Complete license/notice audit in M1/M3. |
