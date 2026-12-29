# ADR-0004: Object Storage & Authenticated Streaming (Reconciled M0.2)

**Status:** Accepted (Reconciled M0.2)  
**Date:** 2026-12-30  
**Authoritative Policies:** [object-storage-license-and-lifecycle-review.md](../engineering/object-storage-license-and-lifecycle-review.md), [share-revocation-and-download-design.md](../architecture/share-revocation-and-download-design.md)  

## Context
MinIO Community Edition is AGPLv3 and archived/unmaintained. Direct S3 pre-signed URLs cannot be immediately revoked once issued.

## Decision
1. **Storage Adapter:** Use `LocalFilesystemStorage` for local development (0 MB RAM) and a replaceable S3-compatible adapter (AWS S3 / Cloudflare R2) for production. **MinIO is rejected.**
2. **Download Pattern:** Use an **authenticated backend streaming proxy** for all protected documents and share links, verifying consent/revocation on every request and HTTP `Range` request.

## Consequences
- **Positive:** Immediate revocation for new requests/range requests; zero AGPLv3 or dead-binary risk locally.
- **Negative:** Backend proxies download bytes (mitigated by async streaming).
