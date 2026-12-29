# Mealth — ABDM FHIR R4 Mapping Specification

**Document Status:** M0.1 Adversarial Review  
**Last Updated:** 2026-12-30  

---

## 1. Pinned Implementation Guide

- **Standard:** HL7 FHIR R4 (`v4.0.1`)
- **Pinned IG:** NRCeS ABDM Implementation Guide **`ndhm.in` v6.5.0** (distinguished from CI/dev builds).

---

## 2. Adapter Mapping Layer (Not 1:1 Table-to-Profile)

`DiagnosticReportRecord` and `PrescriptionRecord` are **`Composition`-based FHIR Document Bundles**, not flat database tables. Mealth will implement a dedicated **FHIR Adapter Layer** in M9:
- `Bundle.entry[0]` = `Composition` (with `subject` → `Patient`, `author` → `Practitioner`, `custodian` → `Organization` using `urn:uuid:` internal references).
- `medical_observations` → `Observation` resources referenced by `DiagnosticReport` inside `DiagnosticReportRecord`.
- `prescriptions` + `medications` → `MedicationRequest` resources inside `PrescriptionRecord`.
- Validated locally via **HAPI FHIR Validator CLI** (`validator_cli.jar -ig nrces.in.ndhm#6.5.0`) before ABDM sandbox submission.
