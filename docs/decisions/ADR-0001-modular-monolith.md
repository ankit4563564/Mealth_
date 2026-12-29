# ADR-0001: Modular Monolith with Async Workers

**Status:** Accepted (M0)  
**Date:** 2026-12-30  

## Context
Mealth is being built by a lean team on a ₹0 initial software budget and an 8 GB RAM local Windows 11 machine, while needing clear domain boundaries across 17 modules.

## Decision
Adopt a **Modular Monolith** in FastAPI with **independently scalable background workers**. Reject microservices, Kafka, and Kubernetes for M1–M6.

## Consequences
- **Positive:** Low memory footprint, single deployment unit, atomic database transactions, fast local iteration.
- **Negative:** Requires discipline to enforce module boundaries via code structure and tests.
