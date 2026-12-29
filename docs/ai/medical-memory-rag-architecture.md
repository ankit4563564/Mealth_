# Mealth — Medical Memory & Hybrid RAG Architecture

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Evidence-First Hybrid Retrieval (Never Vector-Only)

Medical queries require exact date, patient, and biomarker matching—pure vector search fails on dates and numeric thresholds. Mealth combines:
1. **Structured SQL:** Exact filtering on `patient_id`, `report_date`, `document_type`, and `medical_observations`.
2. **PostgreSQL Full-Text Search (FTS):** `tsvector` + GIN index for exact test names, drug names, and doctor names.
3. **Dense Semantic Search (`pgvector`):** HNSW index on `embeddings` for natural-language phrasing.
4. **Reciprocal Rank Fusion (RRF):** Merges lexical and semantic ranks deterministically.

---

## 2. 11-Step Retrieval Sequence

1. Authenticate user (`user_id`).
2. Resolve active `family_id` and authorised `patient_id`.
3. Parse query intent & entities (e.g., `"Papa"`, `"thyroid"`, `"2022"`).
4. Apply **authorisation filters** *before* any retrieval.
5. Query structured SQL (`documents`, `medical_observations`).
6. Run FTS + `pgvector` search on `document_chunks`.
7. Fuse & rank results (RRF).
8. Detect ambiguity or contradictions (surface both, never silently pick one).
9. Perform deterministic calculations (e.g., date deltas) in Python—never in the LLM.
10. Generate grounded response with strict system prompt.
11. Return response with mandatory **source document ID, report date, and page number** citations—or **abstain** if evidence is insufficient.
