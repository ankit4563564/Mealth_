# Mealth — Failure Modes & Resilience

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Failure Mode Matrix

| Component | Failure Scenario | Impact | Mitigation / Recovery |
| :--- | :--- | :--- | :--- |
| **Upload / S3** | Network drop mid-upload | Partial/corrupt file | Multipart/resumable upload or client retry with idempotency key; quarantine rejects corrupt files. |
| **Malware / Invalid File** | Disguised executable or corrupt PDF | Security / parser crash | Magic-byte check, ClamAV scan, sandboxed PDF rendering with strict page/memory limits. |
| **OCR / LLM Provider** | Timeout, rate limit (429), or outage | Document stuck in processing | Exponential backoff + jitter, circuit breaker, fallback provider, dead-letter queue (`FAILED` state with manual retry). |
| **Worker Crash** | OOM or process kill mid-job | Job orphaned | Persistent job state in PostgreSQL, heartbeat/visibility timeout, idempotent stage resumption. |
| **PostgreSQL** | Connection pool exhaustion | API 503s | PgBouncer/SQLAlchemy pool limits, statement timeouts, health checks. |
| **Redis** | Cache/broker restart | Temporary rate-limit reset / queue delay | Redis is non-authoritative; jobs persisted in PostgreSQL outbox can be re-enqueued. |
| **Mobile Client** | Offline or expired JWT | Failed requests | Room local cache for read-only critical data; transparent refresh-token rotation; clear offline UI state. |
