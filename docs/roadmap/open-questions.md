# Mealth — Open Questions & Decisions Requiring Founder Approval

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

1. **Authentication Method for MVP:** Phone OTP (requires SMS provider cost, e.g., MSG91/Twilio) vs. Email + Google Sign-In (₹0 initial cost)?
2. **DPDP Minor Consent Mechanism:** What verifiable parental consent flow will legal counsel approve for `patient_profiles` under 18?
3. **LLM Provider & Data Residency:** Is Gemini API (with zero-retention/enterprise terms) acceptable for MVP, or is India-region hosting mandatory from Day 1?
4. **iOS Developer Sync Cadence:** How will the independent iOS developer consume `/openapi.json` and coordinate breaking changes?
5. **CareCall Scope (M8):** Will CareCall use an external telephony provider (e.g., Exotel/Twilio) and what is the budget?
