# Mealth — Performance Acceptance Criteria

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Targets vs. Measured Baselines

> **Rule:** All values below are **targets** for M1–M10. Measured baselines are `Not yet measured` in M0 and will be recorded on representative hardware.

| Area | Metric | Target | Measured Baseline (M0) |
| :--- | :--- | :--- | :--- |
| **API** | P50 / P95 Latency (non-AI) | < 80 ms / < 250 ms | Not yet measured |
| **RAG** | End-to-End Ask Mealth P95 | < 3,500 ms | Not yet measured |
| **OCR Pipeline** | Single-Page Report Ready | < 15 s | Not yet measured |
| **Database** | Indexed Query P95 | < 30 ms | Not yet measured |
| **Android** | Cold Startup (TTID) | < 1,200 ms | Not yet measured |
| **Android** | Janky / Frozen Frames | < 1% / 0% | Not yet measured |
| **Android** | Crash-Free / ANR | ≥ 99.5% / < 0.1% | Not yet measured |
