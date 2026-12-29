# Mealth — Entity-Relationship Diagram (ERD)

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Core ERD

```mermaid
erDiagram
    users ||--o{ sessions : has
    users ||--o{ family_members : joins
    families ||--o{ family_members : contains
    families ||--o{ patient_profiles : owns
    users ||--o| patient_profiles : "may be"
    patient_profiles ||--o{ consents : "governed by"
    users ||--o{ consents : "granted to"

    patient_profiles ||--o{ documents : owns
    documents ||--o{ document_pages : "split into"
    documents ||--o{ processing_jobs : "processed by"
    documents ||--o{ document_extractions : "yields"
    documents ||--o{ medical_observations : "evidences"
    documents ||--o{ prescriptions : "evidences"
    documents ||--o{ document_chunks : "indexed as"
    document_chunks ||--|| embeddings : "has vector"

    patient_profiles ||--o{ appointments : schedules
    prescriptions ||--o{ medications : contains
    medications ||--o{ medication_schedules : has
    medications ||--o{ inventory_events : tracks
    documents ||--o{ sharing_links : "shared via"
```
