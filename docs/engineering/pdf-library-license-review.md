# Mealth — PDF Library License & Security Review

**Document Status:** M0.1 Adversarial Review  
**Last Updated:** 2026-12-30  

---

## 1. PyMuPDF vs. pypdfium2

| Criterion | PyMuPDF (`fitz`) | `pypdfium2` |
| :--- | :--- | :--- |
| **License** | **AGPLv3** (or commercial Artifex license) | **Apache-2.0 / BSD-3-Clause** (wraps Google PDFium BSD-3-Clause + third-party notices) |
| **Commercial / Proprietary Risk** | High (AGPLv3 copyleft over network boundary) | Low (permissive; must ship PDFium/dependency notices) |
| **Windows Support** | Good | Good (prebuilt wheels) |
| **Rendering & Text Extraction** | Fast, rich | Fast rendering (200 DPI WebP) + text extraction |
| **Security Isolation** | Must run in sandboxed worker | Must run in sandboxed worker with page/memory caps |

**Decision:** **Reject PyMuPDF** for M1+ due to AGPLv3. Select **`pypdfium2`** conditionally, pending full dependency/notice audit in M1.
