# Mealth — Regulatory Assessment Overview

**Document Status:** Draft v1.0 (M0)  
**Assessment Date:** 2026-12-30  

---

## 1. Regulatory Posture Summary

As of **30 December 2026**, Mealth is designed as a **consumer Personal Health Record (PHR) and care coordination platform** in India. It is **not** a medical device, **not** a hospital EMR, and **not** yet an ABDM-certified HIP/HIU.

| Framework | Status as of 2026-12-30 | Impact on Mealth |
| :--- | :--- | :--- |
| **DPDP Act 2023 & Rules 2025** | Notified Nov 13–14, 2025; phased enforcement (Immediate, +1 yr Consent Managers, +18 mo core fiduciary rules) | Build privacy-by-design, itemized notices, consent, security safeguards, and breach workflows now. |
| **CDSCO Medical Device Software Guidance (21 July 2026)** | Final guidance under MDR 2017 | Mealth avoids SaMD classification by excluding diagnosis, treatment, and autonomous clinical scoring. |
| **ABDM / FHIR R4 (NRCeS)** | Voluntary ecosystem standards (`ndhm.in`) | Deferred to M9; ABHA must **not** be mandatory for ordinary Mealth use. |
| **OWASP MASVS v2.1.0** | Industry security baseline | Enforced for Android & iOS clients from M1. |

> **Legal Disclaimer:** This assessment is an engineering & regulatory research baseline, not formal legal advice. Matters flagged as unresolved must be reviewed by Indian healthcare/privacy legal counsel before public launch.
