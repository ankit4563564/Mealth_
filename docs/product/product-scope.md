# Mealth — Product Scope

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Scope Philosophy

Mealth follows a **trust-first, time-to-value** scope strategy:
- **Phase 1 (MVP — M1 to M6):** Family Medical Vault, Document Intelligence, Medical Observations, and Evidence-Backed Medical Memory.
- **Phase 2 (M7 to M8):** Medication Management, Inventory, Appointments, Voice Assistant, and CareCall.
- **Phase 3 (M9 to M10):** ABDM/FHIR R4 Interoperability, Pharmacy Integrations, and Production Hardening.

---

## 2. In-Scope vs. Out-of-Scope (Initial Release)

| Area | In-Scope (MVP: M1–M6) | Deferred (M7–M9) | Explicitly Out-of-Scope |
| :--- | :--- | :--- | :--- |
| **Identity & Family** | Phone/Email OTP or OAuth2, family creation, member profiles, role-based consent | Granular time-bound external doctor sharing | Enterprise hospital/clinic multi-tenancy |
| **Medical Vault** | PDF/Image upload, quarantine & validation, preview, search, download, delete | Bulk ZIP import, WhatsApp bot ingestion | DICOM/PACS 3D radiology viewer |
| **Document Intelligence** | Async OCR, classification, structured extraction, human review/edit | Handwriting-heavy prescription specialisation | Autonomous clinical coding without review |
| **Medical Memory** | Hybrid RAG (SQL + FTS + pgvector), source/page citations, abstention | Multilingual voice Q&A (Hindi, regional) | Open-ended general medical diagnosis chat |
| **Medications & Care** | Prescription document storage & extraction | Schedules, reminders, inventory, CareCall | Autonomous refill ordering without approval |
| **Interoperability** | Internal canonical schema (FHIR-aligned concepts) | ABDM M1/M2/M3, FHIR R4 Bundles, Pharmacy APIs | US HIPAA/Epic/Cerner EHR integrations |

---

## 3. Platform & Client Scope

- **Android (Kotlin / Jetpack Compose):** Primary mobile client developed in-house within the monorepo.
- **iOS (Swift):** Developed independently by another developer against the **exact same FastAPI OpenAPI contracts**.
- **Backend & Workers (Python / FastAPI):** Single modular monolith + asynchronous background workers.
- **Web Admin / Ops:** Internal operational tooling only (failed-job inspection, evaluation dashboards) — no consumer web app in MVP.
