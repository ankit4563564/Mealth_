# Mealth — Low-Resource Development Profile

**Document Status:** Canonical (M0.2)  
**Last Updated:** 2026-12-30  

---

## 1. Verified Local Environment

- **OS:** Windows 11
- **Physical RAM:** ~7.70 GB (~8 GB)
- **Graphics:** Intel(R) Iris(R) Xe Integrated Graphics
- **Discrete GPU:** No confirmed discrete NVIDIA GPU (`nvidia-smi` not found; absence of `nvidia-smi` alone does not prove absence of an NVIDIA GPU, so Windows System Information / Task Manager should be checked if hardware changes).

---

## 2. Resource Budget & Service Limits

| Component | Local Dev Setting | Rationale |
| :--- | :--- | :--- |
| **WSL2 / Docker Desktop** | Max `2.5 GB` RAM in `.wslconfig` | Leaves ~5.2 GB for Windows, IDE, and Android testing. |
| **PostgreSQL 16 + pgvector** | `shared_buffers=128MB`, `work_mem=4MB`, SQLAlchemy `pool_size=5`, `max_overflow=5` | Prevents memory exhaustion. |
| **Redis 7** | `maxmemory 128mb`, `maxmemory-policy noeviction` | Minimal broker footprint. |
| **Object Storage** | `LocalFilesystemStorage` adapter (`0 MB` extra RAM) | Replaces MinIO (archived/AGPLv3). |
| **FastAPI** | Single Uvicorn process (native `venv`) | Avoids container overhead. |
| **Celery Worker** | `--concurrency=1` | Never run multiple heavy workers simultaneously. |
| **OCR (`PaddleOCR` CPU)** | Run on-demand, single-threaded | Do not run ClamAV + PaddleOCR simultaneously. |
| **Malware Scanner** | Lightweight mock/EICAR scanner in dev | ClamAV (~1.5 GB RAM) is **off** by default locally; mandatory in staging/prod. |
| **Test Data Rule** | **Synthetic/de-identified data only** | Never use real patient PHI in local dev. |
| **Android Testing** | Physical Android device via ADB | Avoids Android Emulator RAM overhead (~2–3 GB). |
