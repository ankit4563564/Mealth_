# Mealth — Document Intelligence Pipeline

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Pipeline State Machine

`UPLOADED` → `QUARANTINED` → `VALIDATED` → `PREPROCESSING` → `OCR` → `CLASSIFICATION` → `EXTRACTION` → `VALIDATION` → `INDEXING` → `READY`

Terminal / Exception states: `RETRYING`, `FAILED`, `NEEDS_REVIEW`, `CANCELLED`.

```mermaid
stateDiagram-v2
    [*] --> UPLOADED
    UPLOADED --> QUARANTINED
    QUARANTINED --> VALIDATED: AV & Magic Bytes OK
    QUARANTINED --> FAILED: Malware / Invalid
    VALIDATED --> PREPROCESSING: Render Pages / Deskew
    PREPROCESSING --> OCR
    OCR --> CLASSIFICATION
    CLASSIFICATION --> EXTRACTION
    EXTRACTION --> VALIDATION
    VALIDATION --> INDEXING: Confidence >= Threshold
    VALIDATION --> NEEDS_REVIEW: Low Confidence / Ambiguous
    NEEDS_REVIEW --> INDEXING: User Confirmed
    INDEXING --> READY
    READY --> [*]
```

---

## 2. Stage Contracts

- **PREPROCESSING:** PDF → page images (200 DPI WebP), auto-rotation/deskew, contrast enhancement.
- **OCR:** PaddleOCR (CPU-compatible, Apache-2.0) or PyMuPDF text layer for digital PDFs; preserves bounding boxes & raw text per page.
- **CLASSIFICATION:** Lab Report, Prescription, Discharge Summary, Imaging, Invoice, Other.
- **EXTRACTION:** Structured JSON matching Pydantic schema: `patient_name`, `report_date`, `lab_or_provider`, `tests[]` (`name`, `value`, `unit`, `ref_range`, `printed_flag`), `medications[]` (`name`, `dosage`, `frequency`, `duration`), `confidence`.
- **VALIDATION:** Deterministic checks (valid dates, numeric parseability, non-empty units); flags uncertainty without inventing missing fields.
