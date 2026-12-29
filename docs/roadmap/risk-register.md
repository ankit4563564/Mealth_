# Mealth — Top 20 Risk Register

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

| ID | Risk | Likelihood | Impact | Mitigation |
| :--- | :--- | :--- | :--- | :--- |
| **R-01** | Cross-family data leakage (IDOR / RAG) | Medium | Critical | Server-side consent checks + PostgreSQL RLS + CI IDOR tests. |
| **R-02** | RAG hallucinating medical values | Medium | Critical | Hybrid SQL+FTS+vector, strict grounding, abstention gate, release-blocker evals. |
| **R-03** | OCR misreading decimals/units | High | High | Confidence threshold, `NEEDS_REVIEW`, side-by-side human verification. |
| **R-04** | Wrong patient attribution | Medium | Critical | Explicit patient selection on upload + name-match check. |
| **R-05** | Local hardware (8 GB RAM, no NVIDIA GPU) bottleneck | High | Medium | Lightweight Docker Compose + CPU OCR + Gemini API for local dev. |
| **R-06** | Malicious file upload (polyglot PDF/malware) | Medium | High | Quarantine prefix, magic-byte check, ClamAV, sandboxed PDF rendering. |
| **R-07** | Unintended CDSCO SaMD classification | Low | Critical | No diagnosis/treatment/CDS; echo lab values/flags only. |
| **R-08** | DPDP non-compliance (children's data / notices) | Medium | High | Itemized notices, erasure pipeline, legal review before launch. |
| **R-09** | Refresh token theft / session hijacking | Medium | High | Rotating refresh tokens with reuse detection + Android Keystore. |
| **R-10** | Upload date confused with report date | High | Medium | Separate `uploaded_at` and `report_date` columns & UI labels. |
| **R-11** | Silent unit conversion errors | Medium | High | Preserve raw values/units; never silently convert ambiguous units. |
| **R-12** | AI provider outage / rate limits | Medium | Medium | Provider abstraction, exponential backoff, circuit breaker. |
| **R-13** | Redis crash losing background jobs | Low | High | PostgreSQL `processing_jobs` + `outbox_events` as source of truth. |
| **R-14** | PHI leaked in logs or crash reports | Medium | High | Scrubbing middleware; zero medical values in analytics/Crashlytics. |
| **R-15** | Android/iOS API contract drift | Medium | Medium | Contract-first FastAPI OpenAPI 3.1 + CI schema diff check. |
| **R-16** | Poor Indian handwriting recognition | High | Medium | Flag low-confidence prescriptions as `NEEDS_REVIEW` immediately. |
| **R-17** | Elderly user accessibility barriers | Medium | High | TalkBack, 48 dp targets, 200% font scaling, high-contrast tokens. |
| **R-18** | Pre-signed S3 URL leakage | Low | High | 60-second TTL, private bucket, authenticated endpoint. |
| **R-19** | Scope creep into HMS/EMR | Medium | Medium | Strict MVP P0/P1/P2 gates in `mvp-priorities.md`. |
| **R-20** | Unverified performance claims | Medium | Medium | Macrobenchmark + Perfetto baselines required in M1/M6. |
