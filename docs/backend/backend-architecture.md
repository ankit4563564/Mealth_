# Mealth — Backend Architecture

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Stack & Core Components

- **Framework:** Python 3.12 + FastAPI (async ASGI via Uvicorn/Gunicorn)
- **Validation:** Pydantic v2
- **ORM & Migrations:** SQLAlchemy 2.0 (async `asyncpg`) + Alembic
- **Database:** PostgreSQL 16 + `pgvector`
- **Cache / Broker:** Redis 7
- **Observability:** Structured JSON logs (`structlog`), `X-Correlation-ID` propagation, OpenTelemetry, Prometheus `/metrics`

---

## 2. Internal Package Layout (Planned for M1)

```
backend/app/
  main.py                  # FastAPI app factory, lifespan, exception handlers
  core/                    # Config, DB pool, Redis, Security, Logging, Correlation ID
  modules/
    identity/
    family/
    consent/
    vault/
    document_intelligence/
    observations/
    medications/
    appointments/
    memory_rag/
    sharing/
    audit/
  workers/                 # Celery / ARQ worker entrypoints
```

---

## 3. Cross-Cutting Concerns

- **Central Exception Handling:** Maps domain exceptions (`PermissionDeniedError`, `NotFoundError`, `ValidationError`) to uniform RFC 7807-style error responses—never leaking stack traces or SQL errors.
- **Connection Pooling:** SQLAlchemy async pool (`pool_size=10`, `max_overflow=20`, `pool_pre_ping=True`).
- **Health Checks:** `/health/live` (process alive) and `/health/ready` (PostgreSQL + Redis + S3 reachable).
