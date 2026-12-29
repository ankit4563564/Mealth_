# Mealth — Multilingual Retrieval Evaluation

**Document Status:** M0.1 Adversarial Review  
**Last Updated:** 2026-12-30  

---

## 1. Correction: `bge-small-en-v1.5` Is English-Only

`BAAI/bge-small-en-v1.5` supports **English only** and cannot reliably embed Hindi, Hinglish, or Indian regional-language queries.

---

## 2. MVP Language Strategy

- **MVP (M5–M6):** Support **English + Hinglish/transliterated medical terms** (e.g., *"Papa ki thyroid report 2022"*) via:
  1. **Query Intent & Entity Extraction** (separating `query_language`, `document_language`, and `transliteration`).
  2. **Exact SQL + PostgreSQL FTS** for dates, patient names, and standard test names.
  3. **Multilingual Embeddings (`BGE-M3`):** Evaluate `BGE-M3` (100+ languages, 1024-d) via API or benchmark its CPU/RAM footprint on 8 GB Windows before committing to local execution.
- **Full Indic Script Voice/Text (Hindi, Tamil, etc.):** Targeted for M8 with dedicated Indic-language benchmarks.
