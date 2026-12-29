# Mealth — ABDM & FHIR R4 Interoperability Assessment

**Document Status:** Draft v1.0 (M0)  
**Assessment Date:** 2026-12-30  

---

## 1. Standards & Ecosystem

- **Standard:** HL7 FHIR R4 (v4.0.1) with **NRCeS** India Implementation Guide (`ndhm.in`, e.g., v6.5.0).
- **Terminologies:** SNOMED CT, LOINC, ICD-10.
- **ABDM Milestones:** M1 (ABHA creation/verification), M2 (HIP—sharing structured FHIR Document Bundles), M3 (HIU—requesting records with consent).

---

## 2. Mealth Strategy

- **ABHA Optional:** ABHA must **never** be required for ordinary Mealth use (uploading family PDFs, searching, medication tracking).
- **FHIR-Aligned Internal Schema:** Our `medical_observations` and `prescriptions` tables map cleanly to NRCeS `DiagnosticReportRecord` and `PrescriptionRecord` profiles for future M9 export.
- **No Premature Claims:** Do not claim ABDM integration or certification until sandbox M1–M3 testing and HAPI FHIR Validator checks pass in M9.
