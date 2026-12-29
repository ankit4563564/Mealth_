# Mealth — MVP Priorities

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. MVP Prioritisation Framework

Every feature is evaluated on:
1. **Time-to-Value:** Does it immediately solve the "scattered family records" problem?
2. **Trust & Safety:** Can we guarantee accuracy, privacy, and evidence attribution?
3. **Complexity Cost:** Does it require heavy infrastructure or regulatory clearance before launch?

---

## 2. Priority Tiers

### P0 — Must-Have for MVP (M1–M6)
- **Authentication & Family Isolation:** Secure login, family creation, member profiles, strict server-side authorisation.
- **Medical Vault:** PDF/image upload, malware/MIME validation, S3-compatible storage, preview, download, delete.
- **Document Intelligence:** Async OCR, classification, structured extraction (date, patient, lab, tests, values, units), human review UI.
- **Medical Memory (Hybrid RAG):** Structured SQL + FTS + pgvector retrieval with mandatory source/page citations and abstention.
- **Design System & Accessibility:** Approved brand palette, light/dark themes, TalkBack, 48 dp targets, explicit empty/error/offline states.

### P1 — Fast-Follow (M7–M8)
- **Medication Management & Inventory:** Schedules, reminders, refill tracking (user-confirmed).
- **Appointments & Care Coordination:** Visit tracking and pre-visit summary export.
- **Voice Assistant & CareCall:** Indian-language speech recognition and consent-based CareCall.

### P2 — Ecosystem & Scale (M9–M10)
- **ABDM / FHIR R4 Interoperability:** ABHA linking, HIP/HIU sandbox certification.
- **Pharmacy Integrations:** Partner APIs with explicit user approval.

---

## 3. Complexity Explicitly Deferred
- Microservices, Kafka, Kubernetes (deferred until scale metrics justify).
- Autonomous clinical decision support or diagnostic scoring (out of scope; triggers SaMD/CDSCO Class B/C).
- Consumer web portal (Android + iOS first).
