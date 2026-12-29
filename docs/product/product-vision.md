# Mealth — Product Vision

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  
**Owner:** Product & Principal Architecture Team  

---

## 1. Vision Statement

**Mealth** is an AI-powered **Family Health Intelligence Platform** designed to help families organise, access, understand, and coordinate healthcare information—safely, privately, and with traceable evidence.

In India and globally, family health records are fragmented across WhatsApp chats, email attachments, physical folders, lab portals, and pharmacy receipts. When a parent visits a specialist or an emergency occurs, caregivers struggle to answer basic questions: *"When was Papa's last HbA1c?", "Which thyroid dose did Dr. Sharma prescribe in 2022?", "Is Amma allergic to sulfa drugs?"*

Mealth solves this by turning unstructured family medical documents into a **verified, searchable, evidence-linked family health memory**—while keeping humans in control and never crossing into autonomous diagnosis or treatment.

---

## 2. Target Users & Primary Value

| User Segment | Core Pain Point | Mealth Value Proposition |
| :--- | :--- | :--- |
| **Family Administrators** | Managing scattered PDFs, lab reports, and prescriptions for 3–6 family members. | Centralised, member-isolated Family Medical Vault with instant search and structured timelines. |
| **Caregivers (for Parents/Elders)** | Coordinating appointments, tracking medications, and answering doctor questions remotely. | Consent-based shared access, medication schedules, and evidence-backed Q&A ("Find Papa's 2022 thyroid report"). |
| **Individuals with Chronic Conditions** | Tracking longitudinal lab trends (HbA1c, TSH, creatinine, BP) across different labs. | Longitudinal comparisons linked directly to original report pages and units. |
| **Episodic / Emergency Users** | Needing immediate access to allergies, blood group, and recent prescriptions. | Offline-cached critical summary and fast document retrieval. |

---

## 3. Core Capabilities

1. **Family Medical Vault:** Secure upload, storage, preview, search, download, and revocable sharing of PDFs, images, prescriptions, and lab reports.
2. **Document Intelligence:** Asynchronous OCR, classification, and structured extraction (patient, report date, lab/provider, tests, values, units, reference ranges, medicines) with confidence scoring and human verification.
3. **Medical Memory (Hybrid RAG):** Natural-language and voice retrieval of records grounded in structured SQL + lexical + semantic search, always citing source documents and page numbers.
4. **Medical Insights:** Longitudinal lab parameter comparisons linked to original evidence, without diagnostic claims.
5. **Medication Management:** Prescriptions, schedules, reminders, and medication inventory tracking.
6. **Appointments & Care Coordination:** Appointment tracking, pre-visit summaries, and family care coordination.
7. **Voice Assistant & CareCall:** Multilingual/Indian-language voice retrieval and consent-based CareCall workflows.
8. **Future Interoperability:** ABDM (ABHA, HIP/HIU, FHIR R4) and pharmacy integrations in later milestones.

---

## 4. Non-Goals (Explicit Boundaries)

- **Not a Hospital Management System (HMS) or EMR:** Mealth is a consumer/family Personal Health Record (PHR) and care coordination platform.
- **Not a Diagnostic or Treatment System:** Mealth does not diagnose diseases, recommend treatments, or autonomously alter medication dosages.
- **Not an Unverified AI Chatbot:** Mealth must abstain when evidence is missing or ambiguous and must never fabricate medical values, dates, or citations.
