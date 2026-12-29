# Mealth — Data Lifecycle & Retention

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Retention & Deletion Policy (DPDP-Aligned)

- **Active Medical Records:** Retained as long as the user's account/family is active.
- **Soft Delete vs. Hard Delete:** User-initiated document deletion marks `deleted_at` immediately (hiding from all queries/RAG) and schedules **hard deletion** of S3 objects, `document_chunks`, `embeddings`, and `medical_observations` within 30 days (or immediately on account erasure request).
- **Audit Logs:** Retained for security/compliance (anonymising `user_id` upon account erasure while preserving tamper-evident event structure).
- **Sharing Links:** Automatically expire at `expires_at` or immediately upon `revoked_at` being set.
- **Outbox & Processing Jobs:** Pruned after 90 days once `COMPLETED`.
