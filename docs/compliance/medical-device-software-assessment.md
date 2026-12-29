# Mealth — Medical Device Software (CDSCO) Assessment

**Document Status:** Draft v1.0 (M0)  
**Assessment Date:** 2026-12-30  

---

## 1. CDSCO Guidance (21 July 2026)

On **21 July 2026**, CDSCO released the final **Guidance Document on Medical Device Software (CDSCO/MD/GD/MDSW/01/2026)** under the Medical Devices Rules, 2017 (MDR 2017).
- **Covered (MDSW):** Software with a *medical purpose* (diagnosis, prediction, monitoring, treatment) — Class A to D.
- **Excluded:** General wellness apps, administrative systems, and **EHR/PHR storage systems without medical interpretation functions**.

---

## 2. Feature-by-Feature Classification Risk Table (Provisional)

> **Provisional Status:** All classifications below are **provisional** pending formal review by qualified Indian regulatory counsel. Calling Mealth a "PHR" does **not** automatically exempt every feature.

| Feature | Medical Purpose Risk | Provisional Posture |
| :--- | :--- | :--- |
| Document Storage & Simple Search | Low (excluded general storage/archive) | Non-MDSW |
| OCR / Factual Extraction | Low–Medium (must not alter/interpret) | Non-MDSW if verbatim |
| Report Comparison & Trend Visualisation | Medium (must not imply clinical trend diagnosis) | Non-MDSW if raw values/units only |
| Abnormal Flags | Medium–High (echo lab's printed flag only; no new flagging) | Requires legal review |
| AI Explanations / Recommendations / Risk Scores | **High (likely SaMD/MDSW)** | **Excluded from MVP** |
| Connected-Device Monitoring | **High (SiMD/SaMD)** | **Excluded from MVP** |

**Marketing Guardrails:** Never use words like *"diagnose"*, *"predict"*, *"clinical decision"*, or *"medical advice"* in store listings or UI.
