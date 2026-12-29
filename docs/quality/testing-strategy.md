# Mealth — Testing Strategy

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Test Pyramid & Coverage

### Backend (pytest)
- **Unit Tests:** Domain logic, unit/date parsing, RRF ranking, consent rules.
- **Integration Tests:** Real PostgreSQL + `pgvector` + Redis + MinIO via Testcontainers/Docker Compose; Alembic migration up/down tests.
- **Security & Isolation Tests:** Automated IDOR tests attempting cross-family reads/writes with forged/swapped IDs.
- **Worker & Idempotency Tests:** Duplicate job execution, mid-stage crash recovery, OCR/LLM timeout handling.
- **File Security Tests:** Polyglot PDFs, oversized files, invalid magic bytes.

### Android (JUnit5 / Compose Test / Macrobenchmark)
- **Unit & ViewModel Tests:** `StateFlow` transitions for Loading, Empty, Success, Failure, Offline, Permission-Denied.
- **Compose UI & Accessibility Tests:** Touch target ≥48 dp, TalkBack semantics, 200% font scaling.
- **End-to-End Resilience:** Network drop, expired JWT refresh, process death, revoked family consent.
