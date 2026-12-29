# Mealth — Conceptual Data Model

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Core Modelling Principles

1. **Account Holder ≠ Patient:** A `user` (e.g., Aarav) can manage `patient_profiles` for himself, his parents, and his children. A `patient_profile` may or may not be linked to a `user_id`.
2. **Membership ≠ Unrestricted Access:** Belonging to a `family` does **not** grant automatic access to every member's medical records; access is governed by `consents` and role.
3. **Upload Date ≠ Report Date:** `documents.uploaded_at` is system-generated; `documents.report_date` is the clinical date on the document (nullable if unknown).
4. **Provenance & Verification:** Every `medical_observation` and `prescription` stores `source_document_id`, `source_page_number`, `confidence_score`, `pipeline_version`, and `verification_status` (`AI_EXTRACTED` vs `USER_CONFIRMED`).
5. **No Silent Unit Conversion:** Store `raw_value`, `raw_unit`, `normalized_value` (nullable), and `normalized_unit` (nullable).

---

## 2. Entity Summary

- **Identity:** `users`, `sessions`, `devices`
- **Family & Access:** `families`, `family_members`, `patient_profiles`, `invitations`, `consents`
- **Vault & Pipeline:** `documents`, `document_versions`, `document_pages`, `processing_jobs`, `document_extractions`, `outbox_events`
- **Clinical & Care:** `medical_observations`, `prescriptions`, `medications`, `medication_schedules`, `inventory_events`, `appointments`
- **Memory & Voice:** `document_chunks`, `embeddings` (`pgvector`), `voice_sessions`, `call_events`
- **Governance:** `sharing_links`, `audit_logs`
