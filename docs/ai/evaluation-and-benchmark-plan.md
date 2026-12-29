# Mealth — AI Evaluation & Benchmark Plan

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Benchmark Dataset (To Be Built in M4/M5)

- **100+ representative de-identified/synthetic Indian medical documents:** Multi-page lab reports (Thyrocare, Lal PathLabs, Metropolis style), handwritten/printed prescriptions, discharge summaries, rotated phone photos.
- **200+ evaluation questions:** Exact lookup, date-range filtering, longitudinal comparison, multi-member disambiguation, and unanswerable (abstention) queries.

---

## 2. Metrics & Release Blockers

| Metric | Target | Release Blocker? |
| :--- | :--- | :--- |
| **Cross-Family Disclosure Rate** | `0.0%` | **YES (Automatic Blocker)** |
| **Numeric Claims Without Traceable Evidence** | `0.0%` | **YES (Automatic Blocker)** |
| **Extraction Field Accuracy (Values/Units/Dates)** | ≥ 95% (digital), ≥ 85% (scans) | Gate for M4 |
| **Retrieval Recall@5** | ≥ 92% | Gate for M5 |
| **Abstention Accuracy (Unanswerable Queries)** | ≥ 95% | Gate for M6 |
| **RAG End-to-End Latency (P95)** | < 3.5 s | Target |
