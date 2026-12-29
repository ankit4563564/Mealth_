# Mealth — Deployment Model (Reconciled M0.2)

**Document Status:** Reconciled (M0.2)  
**Last Updated:** 2026-12-30  
**Low-Resource Spec:** [low-resource-development-profile.md](../engineering/low-resource-development-profile.md)  

---

## 1. Local Development (Windows 11, ~7.70 GB RAM, Intel Iris Xe)

- **Docker Compose (WSL2 capped at `2.5 GB`):** `postgres` (PostgreSQL 16 + `pgvector`) and `redis` (Redis 7).
- **Object Storage:** `LocalFilesystemStorage` adapter (`0 MB` extra RAM; MinIO removed).
- **Backend & Workers:** Native Python `venv`, Celery `--concurrency=1`.
- **AI / OCR:** Synthetic/de-identified data only; no production LLM selected yet.

---

## 2. Deployment Topology Diagram

```mermaid
flowchart TB
    subgraph "Local Dev (Docker Compose + Native)"
        DevAPI["FastAPI (Uvicorn)"]
        DevWorker["Background Worker (concurrency=1)"]
        DevPG["PostgreSQL 16 + pgvector"]
        DevRedis["Redis 7"]
        DevFS["LocalFilesystemStorage"]
    end

    subgraph "Cloud Production (Future M10)"
        LB["HTTPS Load Balancer / TLS"]
        ProdAPI["FastAPI Containers (Auto-scale)"]
        ProdWorker["Worker Containers (CPU/GPU)"]
        ProdPG["Managed PostgreSQL + pgvector"]
        ProdRedis["Managed Redis"]
        ProdS3["Managed S3 / R2 (Encrypted)"]
    end
```
