# Mealth — Threat Model

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Threat Matrix (STRIDE-Aligned)

| Threat | Vector | Impact | Controls |
| :--- | :--- | :--- | :--- |
| **Broken Access Control / IDOR** | Modified `document_id` or `patient_id` in API | Cross-family PHI leakage | Server-side consent check on every resource + PostgreSQL RLS defense-in-depth. |
| **Account Takeover / Token Theft** | Stolen refresh token or OTP brute-force | Full family record compromise | Rate-limited OTP, rotating refresh tokens with reuse detection, Android Keystore. |
| **Malicious File Upload** | Polyglot PDF, zip bomb, disguised `.exe` | RCE or DoS in worker | Magic-byte validation, ClamAV quarantine scan, sandboxed PDF rendering, 25 MB/50 page cap. |
| **Sensitive Log / Crash Leakage** | Logging request bodies or PHI in Sentry/Crashlytics | Unencrypted PHI exposure | PII/PHI scrubbing middleware; zero medical values in analytics or crash reports. |
| **AI Provider Exposure** | Sending unnecessary PII (names/phones) to external LLM | Third-party data exposure | Strip direct identifiers before LLM calls where possible; enterprise zero-retention DPA. |
| **Insecure Pre-Signed URLs** | Long-lived or guessable S3 URLs | Unauthorised download | 60-second expiry, private bucket, authenticated endpoint before URL issuance. |
