# Mealth — Storage and File Processing

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Object Storage Layout (Reconciled M0.2)

- **Local:** `LocalFilesystemStorage` adapter (`0 MB` extra RAM; **MinIO is not used**).
- **Production:** Replaceable S3-compatible adapter (AWS S3 or Cloudflare R2, SSE-AES256 / KMS).
- **Prefix Structure (Private, Zero Public Access):**
  - `quarantine/{family_id}/{document_id}/raw` — Initial upload landing zone.
  - `vault/{family_id}/{patient_id}/{document_id}/original.{ext}` — Verified clean original.
  - `vault/{family_id}/{patient_id}/{document_id}/pages/page_{n}.webp` — Rendered/preprocessed page images.

---

## 2. File Security & Validation Rules

A filename or client MIME type is **never** trusted as proof of file safety:
1. **Size Limits:** Max 25 MB per file; max 50 pages per PDF.
2. **Magic-Byte Validation:** Inspect file header (`python-magic`) to allow only `application/pdf`, `image/jpeg`, `image/png`, `image/webp`.
3. **Malware Scanning:** Scan in quarantine via ClamAV (staging/prod) before moving to `vault/`.
4. **Server-Side Checksum:** The backend **always** computes SHA-256 on uploaded bytes (client checksums are advisory only) to verify integrity and detect duplicates.
5. **Sandboxed PDF Rendering:** Render PDFs using **`pypdfium2`** (conditional on M1/M3 license audit; **PyMuPDF is rejected** due to AGPLv3) behind a replaceable PDF interface with strict memory/timeout limits.
