# Mealth — Clinical Safety Boundaries

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Core Safety Stance

Mealth is a **family health record organisation and care coordination platform**—**not** a medical device, diagnostic tool, or treatment system.

---

## 2. Hard Safety Rules (Non-Negotiable)

1. **No Autonomous Diagnosis or Treatment:** Mealth must never state *"You have diabetes"* or *"Increase your dose to 50 mg."* It may only report what is written in verified or extracted records (e.g., *"Your lab report dated 12 Oct 2024 lists HbA1c as 7.2% (Reference: 4.0–5.6%)"*).
2. **Evidence-First Attribution:** Every numeric medical answer must cite the exact source document, report date, and page number.
3. **Distinguish AI-Extracted vs. User-Confirmed:** Unverified OCR/LLM extractions must be clearly badged as `AI-Extracted (Unverified)` until a user confirms them.
4. **Preserve Original Prescriptions:** Never alter, auto-correct, or silently reinterpret a doctor's prescription.
5. **No Silent Unit Conversions:** If one lab reports `mg/dL` and another reports `mmol/L`, display both or flag the unit difference—never silently convert unless a deterministic, clinically verified conversion is explicitly requested and labelled.
6. **Abstain on Ambiguity or Missing Data:** If a query cannot be answered from authorised records, Mealth must abstain clearly.
7. **Surface Contradictions:** If two reports conflict (e.g., different allergies or dates), show both sources rather than picking one silently.
8. **No Autonomous Medication Actions:** No dose changes or pharmacy refill orders without explicit user approval and pharmacy verification.

---

## 3. Clinical Risk Register (Summary)

| Risk ID | Hazard | Severity | Mitigation |
| :--- | :--- | :--- | :--- |
| **CSR-01** | OCR misreads decimal point (e.g., `5.0` → `50`) | High | Confidence threshold, `NEEDS_REVIEW` state, human confirmation badge, original image side-by-side. |
| **CSR-02** | Wrong patient attribution (son's report tagged to father) | Critical | Explicit patient selection on upload, name-match verification, user confirmation. |
| **CSR-03** | RAG hallucinates a normal value when report is missing | Critical | Strict grounding prompt, deterministic SQL lookup, abstention gate, release-blocker evals. |
| **CSR-04** | Upload date confused with report date | Medium | Separate `uploaded_at` and `report_date` columns; UI always labels which date is shown. |
| **CSR-05** | User treats Mealth insight as medical advice | High | Persistent non-diagnostic disclaimer, no diagnostic language, "Consult your doctor" framing. |

---

## 4. Features Requiring Clinical / Regulatory Review Before Launch
- Any automated abnormal-value flagging beyond echoing the lab's printed flag.
- Any drug-drug interaction or allergy-checking alerts.
- Any CareCall automated voice script that discusses medication adherence.
