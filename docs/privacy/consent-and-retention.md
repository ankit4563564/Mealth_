# Mealth — Consent and Retention

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Consent Model

- **Platform Consent (DPDP Notice):** Clear, itemized, plain-language notice at sign-up explaining what data is collected and why.
- **Family Member Consent:** A family admin cannot silently access another adult user's private records without an explicit `consents` grant (`READ`, `UPLOAD`, `MANAGE`).
- **Sharing Consent:** External doctor sharing is **off by default**, time-bound, and revocable at any time.
- **CareCall Consent:** Outbound automated calls require explicit opt-in per patient/caregiver.

---

## 2. Retention & Erasure

- Users can delete individual documents or request full account erasure.
- Erasure cascades to S3 objects, `document_chunks`, `embeddings`, and `medical_observations` within 30 days (immediate soft-delete).
