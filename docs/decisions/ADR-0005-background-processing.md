# ADR-0005: Background Processing with Celery + Redis + Transactional Outbox

**Status:** Accepted (M0)  
**Date:** 2026-12-30  

## Context
OCR, malware scanning, and embedding generation are slow and failure-prone. Redis is not durable primary storage.

## Decision
Use **Celery** (with Redis broker) paired with a **PostgreSQL `processing_jobs` + `outbox_events` table** for durable job state, idempotency, retries, and dead-letter inspection.

## Consequences
- **Positive:** Survives Redis restarts; supports exponential backoff and manual replay.
- **Negative:** Slightly more boilerplate than fire-and-forget tasks, which is justified for medical document reliability.
