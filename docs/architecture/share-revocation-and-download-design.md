# Mealth — Share Revocation & Download Design

**Document Status:** M0.1 Adversarial Review  
**Last Updated:** 2026-12-30  

---

## 1. The Revocation Gap in Direct Pre-Signed URLs

Direct S3 pre-signed URLs **cannot** be immediately revoked once issued; AWS evaluates expiry only when the request starts.

---

## 2. Chosen Pattern: Authenticated Application Streaming Proxy

Mealth selects **Option A: Authenticated Backend Download/Streaming Proxy** for all shared links and sensitive vault downloads:
- `GET /api/v1/shares/{token}/download` (and `GET /api/v1/documents/{id}/download`)
- **Immediate Revocation (New Requests):** Every HTTP request and HTTP `Range` request checks `sharing_links.revoked_at IS NULL AND expires_at > NOW()` in PostgreSQL before streaming bytes from S3/LocalStorage. *(Limitation: revocation stops all new requests and range requests, but cannot retract bytes already delivered in an in-flight stream.)*
- **Caching & Token Hygiene:** Set `Cache-Control: no-store, private` on all protected document responses; never log share tokens or bearer tokens in access logs.
- **PDF Range Requests & Retries:** Supports `Accept-Ranges: bytes` and `206 Partial Content` for smooth mobile PDF viewing and slow-network resume.
- **Server-Side Checksum:** The backend **always** computes SHA-256 on uploaded bytes; client-provided checksums are advisory only.
