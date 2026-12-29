# Mealth — Personas and User Journeys

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Core Personas

### Persona A: Aarav (Family Administrator, 34, Bengaluru)
- **Context:** Tech-savvy, manages health records for himself, his wife, and his parents (living in Pune).
- **Goals:** Keep all lab reports and prescriptions in one place; quickly pull up his father's 2022 thyroid report during a teleconsultation.
- **Constraints:** Needs strict privacy between adult family members; cannot spend hours manually typing lab values.

### Persona B: Meera (Primary Caregiver, 42, Mumbai)
- **Context:** Coordinates care for her elderly mother with diabetes and hypertension.
- **Goals:** Track HbA1c trends over 2 years, manage daily medication schedules, and share recent reports with a specialist.
- **Constraints:** Needs large, readable text, clear error states, and zero confusion between AI-extracted vs. doctor-confirmed data.

### Persona C: Ramesh (Older Adult / Patient, 68, Pune)
- **Context:** Comfortable with basic Android apps and voice, prefers Hindi/English mix.
- **Goals:** View today's medicines, ask simple voice questions about his reports.
- **Constraints:** Needs TalkBack/accessibility support, 48 dp touch targets, and high-contrast typography.

---

## 2. Key User Journeys

Each journey below defines **Intent, Entry Point, Steps, States, Data Dependencies, Permissions, Accessibility, and Success Criteria**.

### Journey 1: Onboarding & Family Creation
- **Intent:** Create an account, set up a family space, and add the first patient profile.
- **Entry Point:** App launch (unauthenticated).
- **Steps:** Sign in (OTP/OAuth) → Create Family (name) → Add Self/Member Profile (name, DOB, relationship) → Land on empty Vault with clear "Upload First Report" CTA.
- **States:** Loading, Empty (no families/members), Success, Failure (network/auth error), Offline.
- **Permissions:** None required at onboarding.
- **Accessibility:** Screen-reader labels on all inputs, dynamic font scaling, ≥48 dp buttons.
- **Success Criteria:** Time-to-first-family < 60 seconds; zero fake/demo data shown as real.

### Journey 2: Uploading a Medical Report
- **Intent:** Securely upload a PDF or photo of a lab report/prescription.
- **Entry Point:** Vault FAB ("Upload") or Share Sheet from WhatsApp/Files.
- **Steps:** Select Patient Profile → Pick PDF/Camera/Gallery → Confirm upload → View `UPLOADED` / `PROCESSING` status → Receive notification when `READY` or `NEEDS_REVIEW`.
- **States:** Loading (upload progress), Success, Failure (file too large, invalid MIME, network drop), Offline (queued/blocked with clear message).
- **Permissions:** Camera/Storage runtime permission only when selected.
- **Success Criteria:** Upload succeeds with checksum verification; user can navigate away while processing runs asynchronously.

### Journey 3: Reviewing Extracted Data
- **Intent:** Verify or correct AI-extracted lab values, dates, and patient attribution.
- **Entry Point:** Document detail screen (`NEEDS_REVIEW` badge).
- **Steps:** View side-by-side/split original document page and extracted fields → Edit any incorrect value/date/unit → Tap "Confirm & Save".
- **States:** Loading, Success, Failure (validation error), Conflict.
- **Success Criteria:** Clear visual distinction between `AI-EXTRACTED` (unverified) and `USER-CONFIRMED` data.

### Journey 4: Asking Mealth (Medical Memory)
- **Intent:** Retrieve specific historical facts ("Find Papa's thyroid report from 2022").
- **Entry Point:** "Ask Mealth" tab or Voice button.
- **Steps:** Select authorised patient (or auto-resolve "Papa") → Submit query → View grounded answer with clickable source document + page chips → Tap chip to open exact PDF/image page.
- **States:** Loading (streaming/thinking), Success (with citations), Abstention ("No 2022 thyroid report found for Papa"), Permission Denied, Offline.
- **Success Criteria:** Zero fabricated numbers; 100% of numeric claims linked to source document & page.

### Journey 5: Longitudinal Report Comparison
- **Intent:** Compare a biomarker (e.g., TSH or HbA1c) across dates.
- **Entry Point:** Patient Insights tab or Observation detail.
- **Steps:** Select biomarker → View chronological chart + table (preserving original units and lab names) → Tap any data point to open source report.
- **States:** Loading, Empty (<2 data points), Unit Mismatch Warning, Success.
- **Success Criteria:** Ambiguous units are never silently converted; chart is TalkBack-accessible.

### Journey 6: Medication, Appointments & Secure Sharing
- **Intent:** View active medications, upcoming appointments, or generate a time-bound revocable share link for a doctor.
- **Steps:** Open Medications/Appointments → Add/Confirm → Or tap "Share" on a document → Set expiry (e.g., 24h) → Generate link → Revoke anytime.
- **Success Criteria:** Sharing defaults to private; revocation takes effect immediately on the server.
