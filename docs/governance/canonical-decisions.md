# Mealth — Canonical Decisions & Authoritative Document Register

**Document Status:** Canonical (M0.2)  
**Last Updated:** 2026-12-30  

---

## 1. Authoritative Documents (Source of Truth)

| Domain | Authoritative Document |
| :--- | :--- |
| **AI Provider Permitted Use** | [ai-provider-permitted-use-matrix.md](../security/ai-provider-permitted-use-matrix.md) |
| **Object Storage & Lifecycle** | [object-storage-license-and-lifecycle-review.md](../engineering/object-storage-license-and-lifecycle-review.md) |
| **PDF Library** | [pdf-library-license-review.md](../engineering/pdf-library-license-review.md) |
| **Android Security** | [mobile-security.md](../security/mobile-security.md) |
| **Document Download & Revocation** | [share-revocation-and-download-design.md](../architecture/share-revocation-and-download-design.md) |
| **Worker Delivery Semantics** | [background-delivery-semantics.md](../architecture/background-delivery-semantics.md) |
| **PostgreSQL RLS & Isolation** | [rls-policy-design.md](../security/rls-policy-design.md) |
| **Low-Resource Dev Profile** | [low-resource-development-profile.md](../engineering/low-resource-development-profile.md) |
| **DPDP Act & Rules** | [dpdp-act-commencement-matrix.md](../compliance/dpdp-act-commencement-matrix.md), [dpdp-rules-commencement-matrix.md](../compliance/dpdp-rules-commencement-matrix.md) |
| **ABDM / FHIR Mapping** | [fhir-mapping-specification.md](../interop/fhir-mapping-specification.md) |

---

## 2. ADR Status Register

| ADR | Status | Summary |
| :--- | :--- | :--- |
| **ADR-0001** | **Accepted** | Modular Monolith (FastAPI) + Async Workers. |
| **ADR-0002** | **Accepted** | PostgreSQL 16 + `pgvector` for SQL, FTS, and Vector Search. |
| **ADR-0003** | **Accepted (Reconciled M0.2)** | Provider-independent AI abstraction; **no production LLM selected yet**; Gemini **NOT APPROVED** for production. |
| **ADR-0004** | **Accepted (Reconciled M0.2)** | `LocalFilesystemStorage` (dev) + S3/R2 adapter (prod); **MinIO rejected**; authenticated backend streaming proxy. |
| **ADR-0005** | **Accepted (Reconciled M0.2)** | Celery + Redis (`acks_late`, lease/heartbeat) + PostgreSQL outbox & sweeper. |
| **ADR-0006** | **Proposed (M1.2)** | Provider-independent M2 auth: Phone OTP primary + Email fallback, dev-only OTP provider, revocable refresh tokens. |

---

## 3. Unresolved Decisions & Owning Milestones

| Decision | Owning Milestone |
| :--- | :--- |
| Production LLM & embedding provider selection (permitted-use + DPA + region) | **M4 / M5** |
| `pypdfium2` + PDFium third-party notice & dependency audit | **M1 / M3** |
| DPDP minor (<18) verifiable parental consent & caregiver authority legal sign-off | **M2 / M10** |
| CDSCO MDSW feature-by-feature legal/regulatory sign-off | **M6 / M10** |
| MVP Authentication method (Phone OTP vs Email/Google Sign-In) | **M2** |
| `BGE-M3` CPU/RAM benchmark vs hosted multilingual embedding API | **M5** |
| CareCall telephony provider & budget | **M8** |
