# Mealth — Object Storage License & Lifecycle Review

**Document Status:** M0.1 Adversarial Review  
**Last Updated:** 2026-12-30  

---

## 1. MinIO Community Edition Finding

- **Status:** MinIO Community Edition (`minio/minio`) is **AGPLv3** and **no longer maintained** (official binaries/Docker images ceased Oct 2025; GitHub repo archived Feb/Apr 2026).
- **Decision:** **Do NOT use MinIO** as the default local or production storage dependency.

---

## 2. Evaluated Alternatives

| Option | License | Maintenance / Windows / Docker | RAM Cost | Verdict |
| :--- | :--- | :--- | :--- | :--- |
| **Local Filesystem Adapter (Dev) + S3/R2 Adapter (Prod)** | Internal (Apache-2.0/MIT `boto3`) | Zero extra container; native Windows | **0 MB extra** | **Recommended for Local Dev (8 GB RAM)** |
| **Garage** | AGPLv3 | Active, lightweight Rust S3-compatible | ~50–100 MB | Viable self-hosted S3 if needed |
| **SeaweedFS** | Apache-2.0 | Active, S3-compatible | ~150–300 MB | Viable if permissive license required |

**Decision:** Implement an abstract `ObjectStorageProvider` interface in M1:
- **Local Dev:** `LocalFilesystemStorage` (0 MB RAM, instant, no AGPLv3 binary).
- **Integration Tests / Prod:** S3-compatible adapter (`boto3` → AWS S3 / Cloudflare R2).
