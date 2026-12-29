# Mealth — Model & Provider Strategy (Reconciled M0.2)

**Document Status:** Reconciled (M0.2)  
**Last Updated:** 2026-12-30  
**Authoritative Policy:** [ai-provider-permitted-use-matrix.md](../security/ai-provider-permitted-use-matrix.md)  

---

## 1. Canonical Provider Posture

- **No production LLM or embedding provider is selected yet.** Model selection is an explicit decision gate in **M4/M5**.
- **Gemini API is NOT APPROVED** for production consumer-facing Mealth workflows under the 23 March 2026 Additional Terms (which restrict under-18 access, clinical/medical-device use, and unpaid-tier sensitive data). Paid billing alone does **not** automatically resolve these use restrictions.
- **No real patient information** may be submitted to Gemini unpaid services, and even synthetic testing on Gemini must wait until applicable use restrictions are verified.
- All AI capabilities remain behind abstract Python interfaces (`OCRProvider`, `LLMProvider`, `EmbeddingProvider`, `SpeechProvider`) so legally suitable external providers or local inference can be evaluated independently.

---

## 2. Local Development (8 GB RAM)

- **OCR:** `PaddleOCR` (CPU, Apache-2.0) + `pypdfium2` (conditional on M1/M3 license audit).
- **Embeddings / LLM:** Evaluated behind provider interfaces using synthetic/de-identified data only.
