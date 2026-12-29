# Mealth — Family Health Intelligence Platform

**Current Milestone:** M1 Foundation (Android + Backend + Local Infrastructure)  
**Architecture Docs:** [docs/README.md](docs/README.md) | [Canonical Decisions](docs/governance/canonical-decisions.md)

---

## Monorepo Structure

```text
Mealth/
  android/             # Kotlin + Jetpack Compose + Material 3 app shell
  backend/             # Python + FastAPI modular-monolith foundation
  infrastructure/      # Docker Compose (PostgreSQL 16 + Redis 7)
  docs/                # M0/M0.1/M0.2 architecture & M1 engineering records
  scripts/             # Helper scripts
  .github/workflows/   # CI workflows for backend & Android
```

## Quickstart (Local Windows 11)

1. Copy `.env.example` to `.env`.
2. Start PostgreSQL and Redis:
   ```powershell
   docker compose -f infrastructure/docker-compose.yml up -d
   ```
3. See [docs/engineering/m1-local-setup-windows.md](docs/engineering/m1-local-setup-windows.md) for backend and Android setup/run commands.
