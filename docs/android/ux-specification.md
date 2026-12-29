# Mealth — UX Specification

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Navigation Architecture (4 Destinations)

Bottom Navigation uses **4 top-level destinations** (chosen over 5-tab mockups to reduce cognitive load for older adults and keep touch targets ≥48 dp):
1. **Home:** Active family member selector, recent reports, upcoming medications/appointments.
2. **Vault:** Searchable, filterable medical documents with upload FAB.
3. **Ask Mealth:** Conversational Medical Memory + Voice entry + clickable evidence citations.
4. **Care:** Medications, appointments, and family/consent settings.

---

## 2. Screen State Matrix (Applicable States Only)

Rather than forcing irrelevant states onto every screen, each screen implements its **applicable** states:
- **Home / Vault:** Loading, Empty, Success, Failure, Offline (cached read-only).
- **Ask Mealth:** Loading, Success, Abstention, Failure, Offline (disabled with message), Permission-Denied (if no patient consent).
- **Upload / Camera:** Loading, Success, Failure, Offline (blocked), Permission-Denied (Camera/Storage).

---

## 3. Data Integrity & Trust UX Rules

- **Never present fake medical data as real.** Any onboarding demo mode must be explicitly labelled `Sample Data (Not Real)`.
- **Evidence Chips:** Every answer in *Ask Mealth* renders clickable chips: `[Thyroid Profile • Oct 2022 • p. 2]`. Tapping opens the exact page of the original document.
