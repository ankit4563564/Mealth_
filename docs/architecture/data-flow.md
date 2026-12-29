# Mealth — Data Flow

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Document Ingestion & Intelligence Flow

```mermaid
flowchart LR
    Client["Mobile Client"] -->|"1. Upload PDF/Image"| API["FastAPI Vault"]
    API -->|"2. Store in Quarantine"| S3Q["S3 Quarantine Prefix"]
    API -->|"3. Create Job (UPLOADED)"| DB["PostgreSQL"]
    API -->|"4. Enqueue Job"| Worker["Ingest Worker"]
    Worker -->|"5. Validate Magic Bytes & AV"| S3Clean["S3 Clean Prefix"]
    Worker -->|"6. Render Pages & OCR"| OCR["OCR Engine"]
    Worker -->|"7. Classify & Extract"| LLM["LLM Extractor"]
    Worker -->|"8. Save Extractions & Chunks"| DB
    Worker -->|"9. Status: READY / NEEDS_REVIEW"| DB
```

---

## 2. Hybrid RAG Retrieval Flow

```mermaid
flowchart TB
    Q["User Query: Papa's 2022 thyroid report"] --> Auth["1. Authenticate & Resolve Family"]
    Auth --> Perm["2. Resolve Authorised Patient (Papa)"]
    Perm --> Intent["3. Parse Intent (Date: 2022, Type: Thyroid)"]
    Intent --> SQL["4. Exact SQL Filter (documents, observations)"]
    Intent --> FTS["5. PostgreSQL FTS (tsvector)"]
    Intent --> Vec["6. pgvector Semantic Search"]
    SQL --> RRF["7. Reciprocal Rank Fusion + Auth Filter"]
    FTS --> RRF
    Vec --> RRF
    RRF --> Check{"8. Evidence Sufficient?"}
    Check -->|No| Abstain["Abstain Clearly"]
    Check -->|Yes| Synth["9. Grounded LLM Synthesis + Citations"]
    Synth --> Resp["10. Return Answer + Doc/Page Links"]
```
