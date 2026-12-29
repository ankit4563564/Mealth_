# ADR-0006: M2 Authentication Direction (Provider-Independent)

**Status:** Proposed / Recommended for M2  
**Date:** 2026-12-30  
**Owning Milestone:** M2  

---

## 1. Context

Mealth is an India-first Family Health Intelligence Platform. M2 introduces user identity, family profiles, consent, and PostgreSQL Row-Level Security (RLS). Before implementing M2, the authentication architecture must be decided without locking into a single SMS/identity vendor or introducing hardcoded secrets.

## 2. Decision

Adopt a **provider-independent authentication architecture** with:
1. **Primary India-first sign-in:** Phone OTP (abstracted behind an `OtpProvider` interface).
2. **Fallback / recovery:** Email sign-in or email verification as a secondary recovery/login channel.
3. **Local development:** A **development-only deterministic OTP provider** (enabled only when `APP_ENV=development`), never active in staging/production.
4. **Production SMS provider:** Deferred as a separate M2/M10 procurement decision (evaluating cost, DLT registration in India, delivery SLA, and abuse/rate-limiting controls). Phone OTP is **not free** and requires per-OTP rate limits and IP/device throttling.
5. **Token lifecycle:** Short-lived signed access tokens + rotating, revocable refresh tokens stored server-side (hashed) to support **session revocation** and **lost-device handling**.
6. **Account recovery:** Explicit recovery flow via verified secondary email or support-assisted identity verification.
7. **Under-18 / Minor policy:** Verifiable parental consent and caregiver authority remain a **separate legal/product gate** (DPDP Act) before enabling minor self-access.

## 3. Non-Goals in M1.2

No authentication code, OTP endpoints, JWT issuance, user tables, or Alembic migrations are created in M1.2.
