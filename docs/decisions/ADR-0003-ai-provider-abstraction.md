# ADR-0003: Provider-Independent AI & OCR Abstraction (Reconciled M0.2)

**Status:** Accepted (Reconciled M0.2)  
**Date:** 2026-12-30  
**Authoritative Policy:** [ai-provider-permitted-use-matrix.md](../security/ai-provider-permitted-use-matrix.md)  

## Context
Local hardware (~8 GB RAM, Intel Iris Xe, no confirmed discrete NVIDIA GPU) cannot run 7B+ local LLMs, and Gemini API Additional Terms (23 Mar 2026) restrict consumer/under-18/clinical use.

## Decision
Define abstract Python interfaces (`OCRProvider`, `LLMProvider`, `EmbeddingProvider`, `SpeechProvider`). **Do not select a production LLM yet.** Keep model selection as an explicit **M4/M5** gate after completing the vendor permitted-use checklist.

## Consequences
- **Positive:** Zero vendor lock-in; prevents deploying a non-compliant AI provider into consumer health workflows.
- **Negative:** Requires completing legal/permitted-use review before M4/M5 production AI integration.
