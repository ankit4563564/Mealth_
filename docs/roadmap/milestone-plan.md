# Mealth — Implementation Milestone Plan (Reconciled M0.2)

**Document Status:** Reconciled (M0.2)  
**Last Updated:** 2026-12-30  

> **Gate Rule:** Compiling alone never marks a milestone complete; all functional, security, and test gates must pass.

---

| Milestone | Scope | Key Dependencies | Acceptance Gate |
| :--- | :--- | :--- | :--- |
| **M0 / M0.1 / M0.2** | Architecture, adversarial review, canonical reconciliation | None | Canonical docs reconciled; critical open gates tracked |
| **M1** | Local PostgreSQL & Redis, `LocalFilesystemStorage` interface, FastAPI foundation, Android foundation, Design System, CI & tests | M0.2 | `/health/ready` green; CI lint/unit tests pass; Android theme & state templates verified |
| **M2** | Auth (OTP/JWT/refresh rotation), Family profiles, Consent & membership, PostgreSQL RLS (`mealth_app` + `FORCE RLS`), cross-family negative tests | M1 | 100% pass on cross-family IDOR & RLS negative tests |
| **M3** | Secure uploads, Quarantine, Malware scanning, PDF processing (`pypdfium2` conditional on audit), Authenticated streaming & `Range` requests | M2 | Upload/streaming/revocation/range tests + malware rejection verified |
| **M4** | OCR & extraction; **synthetic-data evaluation** unless a suitable real-data provider is legally approved | M3 | Extraction accuracy ≥85% scans / ≥95% digital (synthetic/de-identified) |
| **M5** | Evidence-backed RAG, **Provider selection gate**, Multilingual retrieval benchmark, no unsupported numeric answers | M4 | Recall@5 ≥92%, 0% cross-family leak, 0% ungrounded numbers |
| **M6** | Ask Mealth UI, clickable evidence citations, longitudinal comparisons | M5 | Abstention ≥95%, Macrobenchmark baseline recorded |
| **M7** | Medications, schedules, reminders, inventory, appointments | M2, M4 | Zero autonomous dose changes; offline reminders work |
| **M8** | Voice Assistant (Indian languages) & consent-based CareCall | M6, M7 | Explicit consent gate; STT fallback verified |
| **M9** | ABDM (ABHA, HIP/HIU, FHIR R4 `ndhm.in` v6.5.0) & Pharmacy integrations | M2, M4, M7 | HAPI FHIR Validator passes `ndhm.in` |
| **M10** | Production hardening, load tests, pen-test, backup restore drill | All | Zero release blockers; legal/regulatory sign-off |
