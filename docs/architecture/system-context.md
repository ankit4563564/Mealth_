# Mealth — System Context

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Context Overview

Mealth sits at the centre of a family's health information ecosystem, connecting mobile clients (Android & iOS) to a unified FastAPI backend, PostgreSQL/pgvector data store, S3-compatible object storage, and provider-independent AI/OCR/Speech services.

---

## 2. System Context Diagram

```mermaid
flowchart LR
    User["Family Admin / Caregiver / Patient"] --> Android["Android App (Kotlin / Compose)"]
    User --> iOS["iOS App (Swift - External Dev)"]
    Doctor["External Doctor (Read-Only Share Link)"] --> API["Mealth FastAPI Backend"]

    Android --> API
    iOS --> API

    API --> DB["PostgreSQL 16 + pgvector"]
    API --> Redis["Redis (Cache / Broker / Rate Limit)"]
    API --> S3["S3-Compatible Object Storage (MinIO / S3)"]
    API --> Workers["Async Background Workers"]

    Workers --> DB
    Workers --> S3
    Workers --> OCR["OCR / Document AI Provider"]
    Workers --> LLM["LLM / Embedding Provider (Gemini / Open-Source)"]
    Workers --> Push["FCM / APNs Push Notifications"]
    API -.-> ABDM["ABDM Sandbox / FHIR R4 (Future M9)"]
    API -.-> Pharmacy["Pharmacy Partners (Future M9)"]
```

---

## 3. External Boundaries

- **Mobile Clients:** Untrusted network clients; all authorisation, family isolation, and business rules are enforced server-side.
- **AI / OCR Providers:** Abstracted behind internal interfaces; PII/PHI exposure is minimised and governed by provider data-processing agreements.
- **S3-Compatible Storage:** Never exposed publicly; accessed via short-lived, server-authenticated pre-signed URLs or backend-streamed downloads.
