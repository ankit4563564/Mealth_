# Mealth — Security Architecture

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Authentication & Session Lifecycle

```mermaid
sequenceDiagram
    participant App as Android / iOS
    participant API as FastAPI Auth
    participant Redis as Redis
    participant DB as PostgreSQL

    App->>API: POST /auth/otp/verify
    API->>DB: Create session + refresh_token_family
    API-->>App: Access JWT (15m) + Refresh Token (30d)
    App->>API: GET /vault/documents (Bearer JWT)
    API-->>App: 200 OK
    Note over App,API: On 401 Expired
    App->>API: POST /auth/refresh (Refresh Token)
    API->>DB: Rotate token; revoke if reuse detected
    API-->>App: New Access JWT + New Refresh Token
```

---

## 2. Encryption & Secrets

- **In Transit:** TLS 1.3 enforced; HSTS enabled in production.
- **At Rest:** PostgreSQL disk encryption + S3 SSE-AES256/KMS.
- **Secrets Management:** Never commit `.env` or keys to git; use environment/KMS injection in CI/CD and production.
- **Rate Limiting:** Redis sliding-window rate limits on `/auth/*`, `/memory/ask`, and `/vault/upload`.
