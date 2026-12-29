# Mealth — Personal & Health Data Inventory

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Data Classification

| Category | Examples | Sensitivity | Storage |
| :--- | :--- | :--- | :--- |
| **Identity Data** | Name, phone/email, device ID | Confidential (PII) | PostgreSQL (`users`, `devices`) |
| **Profile Data** | Patient name, DOB, gender, relationship | Confidential (PII) | PostgreSQL (`patient_profiles`) |
| **Medical Documents** | Lab PDFs, prescriptions, scans | **Highly Sensitive (PHI)** | S3/MinIO (encrypted) |
| **Extracted Clinical Data** | Lab values, diagnoses, medications | **Highly Sensitive (PHI)** | PostgreSQL (`medical_observations`, `prescriptions`) |
| **Telemetry / Logs** | Correlation ID, latency, error codes | Internal (No PHI) | Structured Logs / Prometheus |
