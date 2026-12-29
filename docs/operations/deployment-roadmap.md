# Mealth — Deployment Roadmap

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Environments

1. **Local (`dev`):** Windows 11 (~8 GB RAM) + Docker Compose (`postgres`, `redis`, `2.5 GB` WSL2 cap) + `LocalFilesystemStorage` + native Python `venv` + physical Android device.
2. **CI (`test`):** GitHub Actions running `pytest`, `ruff`, `mypy`, Android Gradle unit/lint tests, and OpenAPI schema diff checks.
3. **Staging (`staging`):** Cloud single-node or managed PaaS mirror of production with synthetic/de-identified data only.
4. **Production (`prod`):** Managed PostgreSQL + pgvector, Managed Redis, S3/R2, containerised FastAPI & Workers behind TLS load balancer.
