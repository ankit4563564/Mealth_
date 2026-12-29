# Mealth — Background Processing

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Worker Architecture

Heavy, slow, or failure-prone tasks run asynchronously in background workers (Celery with Redis broker, or ARQ—see `ADR-0005`):
- Document quarantine & malware scanning
- PDF page rendering & OCR
- LLM classification & structured extraction
- Chunking & embedding generation
- Push notifications & CareCall triggers

---

## 2. Reliability & Idempotency Guarantees

1. **Persistent Job State & Lease:** Every job has a row in `processing_jobs` in PostgreSQL (`status`, `attempt_count`, `lease_expires_at`, `heartbeat_at`, `last_error`, `pipeline_version`, `started_at`, `completed_at`).
2. **Transactional Outbox & Sweeper:** `outbox_events` ensures DB writes and enqueue events commit atomically. A reconciliation sweeper recovers **both** stuck `UPLOADED`/`RETRYING` jobs **and** expired-lease `PROCESSING` jobs.
3. **At-Least-Once Delivery & Idempotency:** Celery uses `task_acks_late = True`, `task_reject_on_worker_lost = True`, and `visibility_timeout` (1800s) > max job duration. Never assume exactly-once execution; every stage is idempotent.
4. **Retries & Poison Messages:** Exponential backoff with jitter (10s, 30s, 90s, 300s). After 5 retries, poison messages move to `FAILED` (DLQ) for ops inspection and manual replay.
