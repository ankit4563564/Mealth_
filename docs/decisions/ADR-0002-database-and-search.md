# ADR-0002: PostgreSQL 16 + pgvector for Relational, FTS, and Vector Search

**Status:** Accepted (M0)  
**Date:** 2026-12-30  

## Context
Hybrid RAG requires structured SQL filtering (dates, patient IDs), lexical search (drug/test names), and semantic vector search.

## Decision
Use **PostgreSQL 16 with `pgvector`** as the single source of truth for relational data, full-text search (`tsvector`), and vector embeddings.

## Consequences
- **Positive:** Eliminates separate vector DB sync bugs, supports transactional consistency and RLS isolation across embeddings.
- **Negative:** At very large scale (10M+ chunks), may require dedicated read replicas or specialised vector indexing.
