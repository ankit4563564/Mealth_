# Mealth — Background Delivery Semantics & Malware Scanning

**Document Status:** M0.1 Adversarial Review  
**Last Updated:** 2026-12-30  

---

## 1. Celery/Redis Delivery Semantics (At-Least-Once, Never Exactly-Once)

- **Settings:** `task_acks_late = True`, `task_reject_on_worker_lost = True`, `broker_transport_options = {'visibility_timeout': 1800}` (30 min).
- **Idempotency:** Every task carries an `idempotency_key` (`{document_id}:{pipeline_version}:{stage}`). Stages upsert outputs cleanly.
- **Outbox & Reconciliation Sweeper:** A periodic sweeper polls `outbox_events` and `processing_jobs` stuck in `UPLOADED`/`RETRYING` > 10 minutes **or `PROCESSING` with an expired `lease_expires_at` / stale `heartbeat_at`** to re-enqueue lost tasks.
- **Poison Messages:** After 5 failed attempts, job transitions to `FAILED` (DLQ) for ops inspection and manual replay.

---

## 2. Malware Scanning & 8 GB RAM Reality

- **ClamAV** requires ~1.0–1.5 GB RAM for virus signature databases.
- **Local Dev (8 GB RAM):** Use a lightweight mock/EICAR-test scanner or on-demand ClamAV container (disabled when running OCR) to avoid OOM.
- **Staging/Production:** Dedicated ClamAV daemon container is **mandatory**; a failed malware scan **never** transitions to `vault/` or `READY`.
