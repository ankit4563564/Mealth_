# Mealth — Observability and Monitoring

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Three Pillars (Zero-PHI Telemetry)

1. **Structured Logging (`structlog`):** JSON logs with `timestamp`, `level`, `X-Correlation-ID`, `user_id` (hashed/UUID), `family_id`, `module`, `duration_ms`. **Never log medical values, document text, or tokens.**
2. **Metrics (Prometheus + Grafana):**
   - HTTP request rate, error rate (4xx/5xx), latency histograms.
   - Worker queue depth, job duration, retry/DLQ counts.
   - PostgreSQL pool utilisation & S3 upload/download errors.
3. **Distributed Tracing (OpenTelemetry):** Trace requests from FastAPI → PostgreSQL/Redis → Background Worker.
