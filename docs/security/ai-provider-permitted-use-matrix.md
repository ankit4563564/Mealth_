# Mealth — AI Provider Permitted-Use & Vendor Selection Matrix

**Document Status:** M0.1 Adversarial Review  
**Last Updated:** 2026-12-30  
**Primary Source:** Google Gemini API Additional Terms of Service (effective **23 March 2026**)  

---

## 1. Gemini API Suitability Assessment

> **CRITICAL FINDING:** Gemini API is **NOT APPROVED** for production consumer-facing Mealth workflows unless current terms and Mealth's exact intended use are confirmed in writing by Google and/or qualified legal counsel.

| Restriction in Gemini API Additional Terms (23 Mar 2026) | Impact on Mealth | Status |
| :--- | :--- | :--- |
| **Under-18 Restriction:** Prohibited in any app/client *"directed towards or likely to be accessed by individuals under the age of 18."* | Mealth supports family profiles including minors. | **BLOCKER** unless age-gated & counsel-approved. |
| **Clinical / Medical Restriction:** Prohibited *"in clinical practice, to provide medical advice, or in any manner overseen by/requiring medical-device regulatory approval."* | Even non-diagnostic PHR extraction/Q&A sits near this boundary. | **BLOCKER** without written confirmation. |
| **Unpaid Tier Data Use:** Content/responses may be used to improve Google products and reviewed by humans; do not submit sensitive/personal info. | Real patient PHI must **never** be sent to unpaid tier. | **PROHIBITED** for real PHI. |

**Interim Rule:** Only **synthetic or de-identified test data** may be used for provider experiments in M0–M4.

---

## 2. Production Vendor-Selection Checklist

Any production LLM/embedding provider must be evaluated against:
1. Permitted consumer & healthcare/PHR use (written confirmation).
2. Minor-user / family-profile permissibility.
3. Zero-data-retention (ZDR) & no-training-on-API-data DPA.
4. No human review of prompts/responses.
5. Data residency / region (India or DPDP-compliant jurisdiction).
6. Subprocessor list, incident notification SLA, deletion guarantees, and SOC2/ISO 27001 security.
