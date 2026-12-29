# Mealth — India DPDP Act 2023 & Rules 2025 Assessment

**Document Status:** Draft v1.0 (M0)  
**Assessment Date:** 2026-12-30  

---

## 1. Legal Position as of 30 December 2026

- **DPDP Rules, 2025** were notified by MeitY on **13 November 2025** (Official Gazette **14 November 2025**, G.S.R. 846(E)) with a **staggered commencement**:
  - **In Force (Immediate, Nov 2025):** Rules 1–2 (definitions) and Rules 17–21 (Data Protection Board of India setup).
  - **After 1 Year (Nov 2026):** Rule 4 (Consent Managers).
  - **After 18 Months (May 2027):** Rules 3, 5–16, 22–23 (Data Fiduciary notices, security safeguards, breach notifications, parental consent for children's data, retention limits).

---

## 2. Engineering Requirements for Mealth

1. **Itemized Notice (Rule 3):** Plain-language consent notice at onboarding.
2. **Children's Data:** Verifiable parental/guardian consent flow when creating `patient_profiles` for minors (<18 years)—requires legal review of exact verification mechanism.
3. **Security Safeguards:** Encryption, access control, audit logging, and backup testing.
4. **Data Erasure:** Support user-initiated deletion and account erasure.
5. **Cross-Border AI Calls:** Verify whether sending de-identified/minimised text to external LLM APIs triggers any DPDP cross-border restriction (flag for legal counsel).
