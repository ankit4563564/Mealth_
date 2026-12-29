# Mealth — System Architecture

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Architectural Style

Mealth uses a **Modular Monolith** backend with **independently scalable asynchronous background workers**:
- **Single deployable FastAPI service** for synchronous HTTP/REST APIs, authentication, authorisation, and query orchestration.
- **PostgreSQL 16 + pgvector** as the single source of truth for relational data, full-text search (FTS), and vector embeddings.
- **Redis** for ephemeral caching, rate limiting, and task queue brokering (never primary persistence).
- **S3-compatible object storage** (MinIO locally, S3/R2 in cloud) for immutable medical documents and page images.
- **Background Workers** for heavy/slow tasks: malware scanning, PDF rendering, OCR, LLM extraction, chunking/embedding, and notifications.

---

## 2. Backend Component Diagram

```mermaid
flowchart TB
    subgraph "FastAPI Modular Monolith"
        Gateway["API Router / Auth / Rate Limiter / Correlation ID"]
        Identity["Identity & Auth Module"]
        Family["Family & Consent Module"]
        Vault["Medical Vault Module"]
        Obs["Observations & Meds Module"]
        RAG["Medical Memory (Hybrid RAG) Module"]
        Sharing["Secure Sharing & Audit Module"]
    end

    subgraph "Async Workers"
        IngestWorker["Document Intelligence Worker"]
        IndexWorker["Embedding & Indexing Worker"]
        NotifyWorker["Notification & CareCall Worker"]
    end

    Gateway --> Identity
    Gateway --> Family
    Gateway --> Vault
    Gateway --> Obs
    Gateway --> RAG
    Gateway --> Sharing

    Vault -->|"Transactional Outbox / Queue"| IngestWorker
    IngestWorker --> IndexWorker
    Obs --> NotifyWorker
```

---

## 3. Why Not Microservices, Kafka, or Kubernetes in M1–M6?

- **Hardware & Budget Reality:** Local dev runs on Windows 11 with ~8 GB RAM and ₹0 initial budget. Microservices/Kafka/K8s would consume excessive memory and operational overhead without delivering user value.
- **Clean Boundaries First:** Enforcing strict Python package boundaries inside the modular monolith gives us the option to extract a service (e.g., Document Intelligence) later if CPU/GPU scaling demands it.
